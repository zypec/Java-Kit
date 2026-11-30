package dev.zypec.jkit;

import dev.zypec.jkit.log.ComponentLogger;
import dev.zypec.jkit.message.Messages;
import net.kyori.adventure.audience.Audience;

import java.io.File;
import java.util.logging.Logger;

public final class JKit {

    private static File DATA_FOLDER;

    public static void initialize(File dataFolder, Logger logger, Audience console) {
        DATA_FOLDER = dataFolder;

        Messages.initialize();
        ComponentLogger.initialize(logger, console);
    }

    public static File getDataFolder() {
        return DATA_FOLDER;
    }
}
