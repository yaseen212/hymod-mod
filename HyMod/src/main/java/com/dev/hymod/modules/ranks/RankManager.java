package com.dev.hymod.modules.ranks;

import com.dev.hymod.Main;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachment;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RankManager {
    private final Main plugin;
    private final Map<UUID, PermissionAttachment> attachments = new HashMap<>();

    public RankManager(Main plugin) { this.plugin = plugin; }

    public void setPermission(Player player, String perm, boolean value) {
        PermissionAttachment att = attachments.computeIfAbsent(player.getUniqueId(), id -> player.addAttachment(plugin));
        att.setPermission(perm, value);
    }

    public void clear(Player player) {
        PermissionAttachment att = attachments.remove(player.getUniqueId());
        if (att != null) player.removeAttachment(att);
    }
}
