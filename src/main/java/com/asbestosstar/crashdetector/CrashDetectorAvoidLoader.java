package com.asbestosstar.crashdetector;

import java.io.File;
import java.nio.file.Path;

import pl.olafcio.avoid_loader.interfaces.services.stage.IPostLoader;

public class CrashDetectorAvoidLoader implements IPostLoader {

	@Override
	public void acknowledge() {
		CargadoresComun.init(new Path[] { new File("mods").toPath(), new File("plugins").toPath(),
				new File("avoidmods").toPath(), new File("avoidplugins").toPath(),
				new File("avoidaddons").toPath() }, CargadoresComun.CDOrigin.AVOIDLOADER);
	}
}
