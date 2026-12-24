package com.dev.hymod.gui;

import com.dev.hymod.Main;
import com.dev.hymod.gui.SubMenus.RanksGUI;
import com.dev.hymod.modules.essentials.EconomyManager;
import com.dev.hymod.modules.performance.ProfilerManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.entity.Display;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Transformation;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DeviceListener implements Listener {

    private final Main plugin;
    private final EconomyManager economyManager;
    private final Map<UUID, ItemDisplay> activeDisplays = new HashMap<>();

    public DeviceListener(Main plugin, EconomyManager economyManager) {
        this.plugin = plugin;
        this.economyManager = economyManager;
    }

    @EventHandler
    public void onUseDevice(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        ItemStack item = event.getItem();
        if (item == null || !item.hasItemMeta() || !item.getItemMeta().hasCustomModelData()) return;

        if (item.getItemMeta().getCustomModelData() == 1001) {
            event.setCancelled(true);
            Player player = event.getPlayer();

            player.swingMainHand();
            spawnMagicOrbDisplay(player);

            Bukkit.getScheduler().runTaskLater(plugin, () -> AdminMenuGUI.open(player), 4L);
        }
    }

    private void spawnMagicOrbDisplay(Player player) {
        removeDisplay(player.getUniqueId());

        Location eye = player.getEyeLocation();
        Location spawnLoc = eye.clone().add(eye.getDirection().normalize().multiply(0.9)).subtract(0, 0.25, 0);

        ItemStack orbItem = new ItemStack(Material.CLOCK);
        ItemMeta meta = orbItem.getItemMeta();
        if (meta != null) {
            meta.setCustomModelData(1001);
            orbItem.setItemMeta(meta);
        }

        ItemDisplay display = (ItemDisplay) player.getWorld().spawnEntity(spawnLoc, EntityType.ITEM_DISPLAY);
        display.setItemStack(orbItem);
        display.setBillboard(Display.Billboard.CENTER);
        display.setTransformation(new Transformation(
            new Vector3f(0, 0, 0),
            new AxisAngle4f(0, 0, 0, 1),
            new Vector3f(0.6f, 0.6f, 0.6f),
            new AxisAngle4f(0, 0, 0, 1)
        ));

        player.getWorld().spawnParticle(Particle.SOUL_FIRE_FLAME, spawnLoc, 8, 0.15, 0.15, 0.15, 0.01);
        activeDisplays.put(player.getUniqueId(), display);
    }

    @EventHandler
    public void onMenuClose(InventoryCloseEvent event) {
        if (event.getView().getTitle().equals(AdminMenuGUI.TITLE)) {
            removeDisplay(event.getPlayer().getUniqueId());
        }
    }

    @EventHandler
    public void onMenuClick(InventoryClickEvent event) {
        String title = event.getView().getTitle();
        if (!title.equals(AdminMenuGUI.TITLE) && !title.equals(RanksGUI.TITLE)) return;
        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) return;
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) return;

        if (title.equals(RanksGUI.TITLE)) {
            if (clicked.getType() == Material.ARROW) {
                AdminMenuGUI.open(player);
            }
            return;
        }

        switch (event.getSlot()) {
            case 10 -> RanksGUI.open(player);
            case 11 -> {
                double bal = economyManager.getBalance(player.getUniqueId());
                player.sendMessage("§b[HyMod] §fرصيدك الحالي: §6" + economyManager.format(bal));
            }
            case 16 -> {
                double tps = ProfilerManager.getCurrentTPS();
                String mem = ProfilerManager.getMemoryUsage();
                player.sendMessage("§b[HyMod] §fTPS: §a" + String.format("%.2f", tps) + " §7| §fRAM: §e" + mem);
            }
            default -> player.sendMessage("§b[HyMod] §fتم فتح قسم: " + clicked.getItemMeta().getDisplayName());
        }
    }

    private void removeDisplay(UUID uuid) {
        ItemDisplay display = activeDisplays.remove(uuid);
        if (display != null && !display.isDead()) {
            display.remove();
        }
    }
}
