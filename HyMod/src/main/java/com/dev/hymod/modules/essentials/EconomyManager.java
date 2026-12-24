package com.dev.hymod.modules.essentials;

import com.dev.hymod.Main;
import com.dev.hymod.core.DatabaseManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class EconomyManager {
    private final Main plugin;
    private final DatabaseManager db;
    private final String currencyName;
    private final double startingBalance;

    public EconomyManager(Main plugin, DatabaseManager db) {
        this.plugin = plugin;
        this.db = db;
        this.currencyName = plugin.getConfig().getString("currency.name", "Hy");
        this.startingBalance = plugin.getConfig().getDouble("currency.starting-balance", 100.0);
    }

    public double getBalance(UUID uuid) {
        try (PreparedStatement ps = db.getConnection().prepareStatement("SELECT balance FROM economy WHERE uuid = ?")) {
            ps.setString(1, uuid.toString());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("balance");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        setBalance(uuid, startingBalance);
        return startingBalance;
    }

    public void setBalance(UUID uuid, double amount) {
        try (PreparedStatement ps = db.getConnection().prepareStatement(
                "INSERT INTO economy (uuid, balance) VALUES (?, ?) ON CONFLICT(uuid) DO UPDATE SET balance = ?")) {
            ps.setString(1, uuid.toString());
            ps.setDouble(2, Math.max(0, amount));
            ps.setDouble(3, Math.max(0, amount));
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addBalance(UUID uuid, double amount) { setBalance(uuid, getBalance(uuid) + amount); }

    public boolean removeBalance(UUID uuid, double amount) {
        double current = getBalance(uuid);
        if (current < amount) return false;
        setBalance(uuid, current - amount);
        return true;
    }

    public String getCurrencyName() { return currencyName; }
    public String format(double amount) { return String.format("%.2f %s", amount, currencyName); }
}
