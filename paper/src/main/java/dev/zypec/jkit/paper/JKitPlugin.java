package dev.zypec.jkit.paper;

import dev.zypec.jkit.JKit;
import dev.zypec.jkit.log.ComponentLogger;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class JKitPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        JKit.initialize(getDataFolder(), getLogger(), getServer().getConsoleSender());
        ComponentLogger.info("<success>JKit hooked!");
    }
}
