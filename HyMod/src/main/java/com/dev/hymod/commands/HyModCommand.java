package com.dev.hymod.commands;

import com.dev.hymod.gui.AdminMenuGUI;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;

public class HyModCommand implements CommandExecutor {

    public static ItemStack createAdminDevice() {
        ItemStack device = new ItemStack(Material.CLOCK);
        ItemMeta meta = device.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§b§lHyMod §7- §fالكرة السحرية للإدارة");
            meta.setLore(List.of(
                "§7اضغط كليك يمين لفتح لوحة التحكم",
                "§8(Ranks • Essentials • Hy • CoreProtect • WorldEdit)"
            ));
            meta.setCustomModelData(1001);
            device.setItemMeta(meta);
        }
        return device;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cهذا الأمر للاعبين فقط!");
            return true;
        }
        if (args.length > 0 && args[0].equalsIgnoreCase("device")) {
            player.getInventory().addItem(createAdminDevice());
            player.sendMessage("§aتم إعطاؤك كرة §bHyMod§a السحرية! اضغط كليك يمين لاستخدامها.");
            return true;
        }
        player.swingMainHand();
        AdminMenuGUI.open(player);
        return true;
    }
}
