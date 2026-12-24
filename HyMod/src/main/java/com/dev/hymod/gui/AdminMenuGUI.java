package com.dev.hymod.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;

public class AdminMenuGUI {

    public static final String TITLE = "§8» §b§lHyMod §fلوحة الإدارة";

    public static void open(Player player) {
        Inventory gui = Bukkit.createInventory(null, 27, TITLE);

        gui.setItem(10, createIcon(Material.NAME_TAG, "§e§lالرتب والصلاحيات", List.of("§7مشابه لـ LuckPerms")));
        gui.setItem(11, createIcon(Material.GOLD_INGOT, "§6§lعملات Hy والاقتصاد", List.of("§7عرض وإدارة رصيد Hy")));
        gui.setItem(12, createIcon(Material.ENDER_PEARL, "§a§lالأوامر الأساسية", List.of("§7Spawn • Homes • Kits")));
        gui.setItem(13, createIcon(Material.SPYGLASS, "§6§lمكافحة التخريب", List.of("§7CoreProtect - تسجيل و Rollback")));
        gui.setItem(14, createIcon(Material.WOODEN_AXE, "§d§lالبناء والحماية", List.of("§7WorldEdit + WorldGuard")));
        gui.setItem(15, createIcon(Material.SHIELD, "§c§lمكافحة الهاكات", List.of("§7GrimAC - فحص السرعة والطيران")));
        gui.setItem(16, createIcon(Material.REDSTONE_TORCH, "§b§lالأداء والعالم", List.of("§7Chunky + Spark (TPS/MSPT)")));

        player.playSound(player.getLocation(), Sound.BLOCK_IRON_TRAPDOOR_OPEN, 0.7f, 1.3f);
        player.openInventory(gui);
    }

    private static ItemStack createIcon(Material mat, String name, List<String> lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }
}
