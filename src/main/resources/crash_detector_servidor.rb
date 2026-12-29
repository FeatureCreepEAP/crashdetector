#!/usr/bin/env ruby
# -*- coding: utf-8 -*-

require 'cgi'
require 'time'
require 'fileutils'
require 'uri'  # Necesario para analizar y validar URLs

# Configuraci?n
DIRECTORIO_INFORMES = File.expand_path('informes')
DOMINIOS_PERMITIDOS = ['securelogger.net', 'curseforge.com', 'discord.gg', 'qq.com', 'mclo.gs','mikumikudance.jp','egoism.jp','nvidia.com','amd.com','intel.com',"pastes.dev"]
ENLACE_SALA_MATRIX = 'https://matrix.to/#/#moddingmc:matrix.org'

begin
  FileUtils.mkdir_p(DIRECTORIO_INFORMES) unless File.directory?(DIRECTORIO_INFORMES)

  # Limpiar archivos antiguos
  Dir.glob("#{DIRECTORIO_INFORMES}/*.html").each do |archivo|
    File.delete(archivo) if File.mtime(archivo) < (Time.now - 3 * 86400)
  end

  cgi = CGI.new

  if cgi.request_method == 'POST'
    html_original = cgi.params['html_content']&.first&.force_encoding('UTF-8')
    raise "Contenido HTML no recibido" if html_original.nil? || html_original.empty?

    # --- NUEVO: Normalizar entrada a UTF-8 de forma segura (evitar ��) ---
    # Re-encode desde binario para reemplazar bytes inválidos o no definidos.
    html_normalizado_utf8 = html_original.encode('UTF-8', 'binary', invalid: :replace, undef: :replace, replace: '')

    # Sanitizaci?n mejorada
    html_sanitizado = html_normalizado_utf8.dup
    html_sanitizado.gsub!(/<script\b[^>]*>.*?<\/script>/im, '')
    html_sanitizado.gsub!(/on\w+\s*=\s*['"][^'"]*['"]/i, '')

    # Filtrado de dominios
    html_sanitizado.gsub!(%r{<(img|a)\b([^>]*?)(src|href)=["']([^"']+)["']}i) do |match|
      tag = $1.downcase
      attr = $3.downcase
      url = $4
      # El fragmento de esta sala contiene un segundo '#', que URI.parse no admite.
      next match if tag == 'a' && attr == 'href' && url == ENLACE_SALA_MATRIX

      begin
        uri = URI.parse(url)
        dominio = uri.host.to_s.downcase
        if DOMINIOS_PERMITIDOS.any? { |permitido| dominio == permitido || dominio.end_with?(".#{permitido}") }
          match
        else
          tag == 'img' ? %(<#{tag} #{attr}="" alt="Imagen bloqueada">) : %(<#{tag} href="#">Enlace bloqueado</#{tag}>)
        end
      rescue URI::InvalidURIError
        tag == 'img' ? %(<#{tag} #{attr}="" alt="URL inv?lida">) : %(<#{tag} href="#">URL inv?lida</#{tag}>)
      end
    end

    # --- NUEVO: Asegurar <meta charset="utf-8"> para que el navegador renderice bien ---
    # Si existe <head>, insertamos tras él; si no, lo añadimos al principio.
    unless html_sanitizado =~ /<meta\s+charset\s*=/i || html_sanitizado =~ /<meta\s+http-equiv=["']Content-Type["']/i
      if html_sanitizado =~ /<head\b[^>]*>/i
        html_sanitizado.sub!(/(<head\b[^>]*>)/i, "\\1\n<meta charset=\"utf-8\">\n")
      else
        html_sanitizado = "<meta charset=\"utf-8\">\n" + html_sanitizado
      end
    end

    # Guardar archivo con el contenido sanitizado
    nombre_archivo = Time.now.utc.strftime("%Y%m%d%H%M%S.html")
    ruta_archivo = File.join(DIRECTORIO_INFORMES, nombre_archivo)
    # --- NUEVO: Escribir explícitamente en UTF-8 para evitar desajustes de plataforma ---
    File.open(ruta_archivo, 'w:utf-8') do |f|
      f.write(html_sanitizado) # Solo escribir el contenido sanitizado
    end

    # Respuesta con URL
    url_nuevo = "https://asbestosstar.egoism.jp/crash_detector/#{File.basename(DIRECTORIO_INFORMES)}/#{CGI.escape(nombre_archivo)}"
    # --- NUEVO: Enviar cabecera con charset para clientes que lean la respuesta directa ---
    cgi.out('status' => '200 OK', 'Content-Type' => 'text/plain; charset=utf-8') { url_nuevo }
  else
    cgi.out('status' => '405 Method Not Allowed', 'Content-Type' => 'text/plain; charset=utf-8') { 'M?todo no permitido' }
  end
rescue => e
  puts "Content-Type: text/plain; charset=utf-8"
  puts "Status: 500 Internal Server Error"
  puts
  # Mensajes de error en UTF-8 (el servidor debe respetar la cabecera anterior)
  puts "Error: #{e.message}"
  puts "Tiempo: #{Time.now.utc}"
end

