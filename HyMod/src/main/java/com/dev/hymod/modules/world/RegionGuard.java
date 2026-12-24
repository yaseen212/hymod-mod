package com.dev.hymod.modules.world;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class RegionGuard implements Listener {
    private boolean pvpEnabled = false;

    @EventHandler
    public void onBreak(BlockBreakEvent e) { }

    @EventHandler
    public void onPvP(EntityDamageByEntityEvent e) {
        if (!pvpEnabled && e.getEntity() instanceof org.bukkit.entity.Player && e.getDamager() instanceof org.bukkit.entity.Player) {
            e.setCancelled(true);
        }
    }
}
