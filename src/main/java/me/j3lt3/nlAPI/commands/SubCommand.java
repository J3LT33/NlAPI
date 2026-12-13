package me.j3lt3.nlAPI.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public interface SubCommand {
    void execute(CommandSender sender, String[] args);
    void execute(Player sender, String[] args);
}
