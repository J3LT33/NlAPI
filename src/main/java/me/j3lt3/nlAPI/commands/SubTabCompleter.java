package me.j3lt3.nlAPI.commands;

import org.bukkit.command.CommandSender;

import java.util.List;

public interface SubTabCompleter {
    List<String> tabComplete(CommandSender s, String[] a);
}
