package com.dev.hymod.gui.SubMenus;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;

public class RanksGUI {
    public static final String TITLE = "§8» §e§lالرتب والصلاحيات";

    public static void open(Player player) {
        Inventory gui = Bukkit.createInventory(null, 27, TITLE);
        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta meta = back.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§cرجوع للقائمة الرئيسية");
            meta.setLore(List.of("§7اضغط للعودة إلى لوحة HyMod"));
            back.setItemMeta(meta);
        }
        gui.setItem(22, back);
        player.openInventory(gui);
    }
}
