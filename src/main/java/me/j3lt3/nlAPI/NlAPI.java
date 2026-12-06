package me.j3lt3.nlAPI;

import org.bukkit.plugin.java.JavaPlugin;

public final class NlAPI {

    private static JavaPlugin plugin;

    public static void init(JavaPlugin plugin, String prefix) {
        NlAPI.plugin = plugin;
    }
}
