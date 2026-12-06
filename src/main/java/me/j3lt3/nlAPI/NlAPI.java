package me.j3lt3.nlAPI;

import org.bukkit.plugin.java.JavaPlugin;

public final class NlAPI {

    private static JavaPlugin plugin;

    public static void init(JavaPlugin plugin) {
        NlAPI.plugin = plugin;
    }

    public static JavaPlugin getPlugin() {
        return plugin;
    }
}