package com.dev.hymod.modules.anticheat;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class CheckListener implements Listener {
    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        if (e.getPlayer().hasPermission("hymod.anticheat.bypass")) return;
        double dist = e.getFrom().distance(e.getTo());
        if (dist > 1.5 && !e.getPlayer().isFlying() && !e.getPlayer().isGliding()) {
            e.setCancelled(true);
        }
    }
}
