package com.dev.hymod;

import com.dev.hymod.commands.HyModCommand;
import com.dev.hymod.core.DatabaseManager;
import com.dev.hymod.gui.DeviceListener;
import com.dev.hymod.modules.anticheat.CheckListener;
import com.dev.hymod.modules.coreprotect.ActionLogger;
import com.dev.hymod.modules.essentials.EconomyCommand;
import com.dev.hymod.modules.essentials.EconomyManager;
import com.dev.hymod.modules.essentials.TeleportCommands;
import com.dev.hymod.modules.ranks.RankManager;
import com.dev.hymod.modules.world.RegionGuard;
import org.bukkit.plugin.java.JavaPlugin;

import java.sql.SQLException;

public class Main extends JavaPlugin {

    private DatabaseManager databaseManager;
    private RankManager rankManager;
    private EconomyManager economyManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        databaseManager = new DatabaseManager(this);
        try {
            databaseManager.connect();
            getLogger().info("Database (SQLite) connected successfully!");
        } catch (SQLException e) {
            getLogger().severe("Failed to connect to SQLite database: " + e.getMessage());
        }

        rankManager = new RankManager(this);
        economyManager = new EconomyManager(this, databaseManager);

        if (getCommand("hymod") != null) {
            getCommand("hymod").setExecutor(new HyModCommand());
        }
        if (getCommand("hy") != null) {
            getCommand("hy").setExecutor(new EconomyCommand(this, economyManager));
        }
        TeleportCommands teleportCommands = new TeleportCommands(this);
        if (getCommand("setspawn") != null) {
            getCommand("setspawn").setExecutor(teleportCommands);
        }
        if (getCommand("spawn") != null) {
            getCommand("spawn").setExecutor(teleportCommands);
        }

        getServer().getPluginManager().registerEvents(new DeviceListener(this, economyManager), this);
        getServer().getPluginManager().registerEvents(new ActionLogger(this), this);
        getServer().getPluginManager().registerEvents(new RegionGuard(), this);
        getServer().getPluginManager().registerEvents(new CheckListener(), this);

        getLogger().info("HyMod v1.0.0 enabled with Hy currency & Magic Orb!");
    }

    @Override
    public void onDisable() {
        if (databaseManager != null) {
            databaseManager.close();
        }
        getLogger().info("HyMod disabled.");
    }

    public DatabaseManager getDatabaseManager() { return databaseManager; }
    public RankManager getRankManager() { return rankManager; }
    public EconomyManager getEconomyManager() { return economyManager; }
}
