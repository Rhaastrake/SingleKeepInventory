package com.michelegarofalo.singlekeepinventory;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    private KeepListener listener;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        // Listener per gestire morti dei giocatori
        listener = new KeepListener(this);
        getServer().getPluginManager().registerEvents(listener, this);

        // Comando /keepinv
        getCommand("keepinv").setExecutor(new KeepCommand(this));
    }
}
