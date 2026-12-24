package com.dev.hymod.modules.coreprotect;

import com.dev.hymod.Main;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;

public class ActionLogger implements Listener {
    private final Main plugin;

    public ActionLogger(Main plugin) { this.plugin = plugin; }

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        plugin.getLogger().info("[CoreProtect] " + e.getPlayer().getName() + " broke " + e.getBlock().getType());
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        plugin.getLogger().info("[CoreProtect] " + e.getPlayer().getName() + " placed " + e.getBlock().getType());
    }
}
