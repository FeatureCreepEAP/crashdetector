package com.asbestosstar.crashdetector.gui.tipos.waifu;

import static org.junit.jupiter.api.Assertions.*;

import java.net.URI;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.config.json.Json;

class PruebaProyectosVisualesWaifu {
	@Test
	void construyeElEnlaceModrinthSoloConUnIdValido() {
		assertEquals(URI.create("https://modrinth.com/mod/ix6R9acn"), ProyectosVisualesWaifu.enlace(false, "ix6R9acn"));
		assertNull(ProyectosVisualesWaifu.enlace(false, "../proyecto"));
		assertNull(ProyectosVisualesWaifu.enlace(false, "null"));
		assertNull(ProyectosVisualesWaifu.enlace(false, ""));
		assertEquals("1252460", ProyectosVisualesWaifu.id(true, 1252460));
		assertNull(ProyectosVisualesWaifu.id(true, -1));
		assertNull(ProyectosVisualesWaifu.enlace(true, -1));
		assertNull(ProyectosVisualesWaifu.enlace(true, "459857/otro"));
	}

	@Test
	void abreSoloPaginasDeProyectosCurseForge() {
		String pagina = "https://www.curseforge.com/minecraft/mc-mods/ferritecore";
		assertEquals(URI.create(pagina), ProyectosVisualesWaifu.enlaceCurseForge(pagina));
		assertNull(ProyectosVisualesWaifu.enlaceCurseForge("https://www.curseforge.com@ejemplo.org/minecraft/mod"));
		assertNull(ProyectosVisualesWaifu.enlaceCurseForge("https://ejemplo.org/minecraft/mod"));
		assertNull(ProyectosVisualesWaifu.enlaceCurseForge("http://www.curseforge.com/minecraft/mod"));
		assertNull(ProyectosVisualesWaifu.enlaceCurseForge(null));
	}
	@Test
	void enlazaTlmodsSoloConIdFuenteYRutaValidos() {
		String proyecto = "https://www.curseforge.com/minecraft/mc-mods/ferritecore";
		String respuesta = "{\"content\":[{\"id\":429235,\"linkProject\":\"" + proyecto + "\",\"lanName\":\"forge\"},"
				+ "{\"id\":459857,\"linkProject\":\"" + proyecto + "\",\"lanName\":\"ferritecore-fabric\"}]}";
		assertEquals(URI.create("https://tlmods.org/en/mods/ferritecore-fabric"),
				ProyectosVisualesWaifu.enlaceTlmods("459857", Json.leer(respuesta)));
		assertNull(ProyectosVisualesWaifu.enlaceTlmods("123", Json.leer(respuesta)));
		assertNull(ProyectosVisualesWaifu.enlaceTlmods("459857", Json.leer(respuesta.replace(proyecto, "https://modrinth.com/mod/ferrite-core"))));
		assertNull(ProyectosVisualesWaifu.enlaceTlmods("459857", Json.leer(respuesta.replace("ferritecore-fabric", "../otro"))));
	}

	@Test
	void agrupaLasDescargasSinPerderLasOtrasCeldas() {
		String[] fila = {"26.4", "Fabric", "FerriteCore", "459857", "uXXizFIs", "2", "grupo:artefacto"};
		Object[] celdas = DescargasVisualesWaifu.combinar(fila, 3, 2);
		assertEquals(6, celdas.length);
		assertEquals("2", celdas[4]);
		assertEquals("grupo:artefacto", celdas[5]);
		DescargasVisualesWaifu descargas = (DescargasVisualesWaifu) celdas[3];
		ProyectosVisualesWaifu proyectos = new ProyectosVisualesWaifu();
		assertEquals(URI.create("https://modrinth.com/mod/uXXizFIs"), descargas.enlaceEn(proyectos, 14));
		assertEquals(URI.create("https://waifu.neoforged.net/api/mod_url/459857"),
				descargas.enlaceEn(proyectos, 42));
		for (int x : new int[] {0, 70, DescargasVisualesWaifu.ANCHO}) {
			assertNull(descargas.enlaceEn(proyectos, x));
		}
		String[] version = {"26.4", "Fabric"};
		assertSame(version, DescargasVisualesWaifu.combinar(version, 3, 2));
	}
}
