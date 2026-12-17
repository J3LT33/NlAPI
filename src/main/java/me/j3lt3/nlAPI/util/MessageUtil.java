package me.j3lt3.nlAPI.util;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Map;

public class MessageUtil {

    private static String prefix = "&8[&6NLAPI&8] &r";
    private static String noPermission = "&cJe hebt geen permissions tot dit command.";

    public static void setPrefix(String prefix) {
        MessageUtil.prefix = prefix;
    }
    public static void setNoPermission(String noPermission) {
        MessageUtil.noPermission = noPermission;
    }

    public static String getPrefix() {
        return prefix;
    }

    public static String color(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    public static void sendPrefix(CommandSender s) {
        s.sendMessage(color(prefix));
    }

    public static void noPermissions(CommandSender s) {
        s.sendMessage(color(noPermission));
    }

    public static void sendPrefix(Player p) {
        p.sendMessage(color(prefix));
    }

    public static void send(CommandSender sender, String message) {
        message = message.replace("{prefix}", prefix);
        sender.sendMessage(color(message));
    }

    public static void send(Player player, String message) {
        message = message.replace("{prefix}", prefix);
        player.sendMessage(color(message));
    }

    public static void send(CommandSender sender, String message, Map<String, String> placeholders) {
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            message = message.replace(entry.getKey(), entry.getValue());
        }
        send(sender, message);
    }
}
