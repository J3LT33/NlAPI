package me.j3lt3.nlAPI;

import org.bukkit.plugin.java.JavaPlugin;

public final class NlAPI {

    private static JavaPlugin plugin;
    private static String prefix;

    private NlAPI() {}

    public static void init(JavaPlugin plugin, String prefix) {
        NlAPI.plugin = plugin;
        NlAPI.prefix = prefix;
    }

    public static JavaPlugin getPlugin() {
        return plugin;
    }

    public static String getPrefix() {
        return prefix;
    }

    public static boolean isInitialized() {
        return plugin != null;
    }
}