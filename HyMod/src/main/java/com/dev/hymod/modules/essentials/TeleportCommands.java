package com.dev.hymod.modules.essentials;

import com.dev.hymod.Main;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TeleportCommands implements CommandExecutor {
    private final Main plugin;

    public TeleportCommands(Main plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;

        if (cmd.getName().equalsIgnoreCase("setspawn")) {
            plugin.getConfig().set("spawn", p.getLocation());
            plugin.saveConfig();
            p.sendMessage("§aتم حفظ موقع الـ Spawn!");
            return true;
        }
        if (cmd.getName().equalsIgnoreCase("spawn")) {
            Location loc = plugin.getConfig().getLocation("spawn");
            if (loc != null) p.teleport(loc);
            else p.sendMessage("§cلم يتم تحديد الـ Spawn بعد.");
            return true;
        }
        return false;
    }
}
