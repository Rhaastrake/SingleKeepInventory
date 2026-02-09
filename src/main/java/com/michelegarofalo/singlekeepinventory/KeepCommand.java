package com.michelegarofalo.singlekeepinventory;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;

public class KeepCommand implements CommandExecutor {
    private final Main plugin;

    public KeepCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("keepinv.use")) {
            sender.sendMessage("Non hai il permesso");
            return true;
        }

        if (args.length != 1) {
            sender.sendMessage("Uso corretto: /keepinv <player>");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            sender.sendMessage("Giocatore offline o non trovato. Puoi comunque usare UUID nel config.");
            return true;
        }

        List<String> uuids = plugin.getConfig().getStringList("keep-uuids");

        // Salva UUID con nome del giocatore come commento
        String idWithName = target.getUniqueId().toString() + " # " + target.getName();
        if (uuids.stream().anyMatch(s -> s.startsWith(target.getUniqueId().toString()))) {
            uuids.removeIf(s -> s.startsWith(target.getUniqueId().toString())); // rimuove anche eventuale nome
            sender.sendMessage("KeepInventory rimosso per " + target.getName());
        } else {
            uuids.add(idWithName);
            sender.sendMessage("KeepInventory abilitato per " + target.getName());
        }

        plugin.getConfig().set("keep-uuids", uuids);
        plugin.saveConfig();

        return true;
    }
}