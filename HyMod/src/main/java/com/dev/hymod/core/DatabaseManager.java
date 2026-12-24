package com.dev.hymod.core;

import com.dev.hymod.Main;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private final Main plugin;
    private Connection connection;

    public DatabaseManager(Main plugin) { this.plugin = plugin; }

    public void connect() throws SQLException {
        File dbFile = new File(plugin.getDataFolder(), "hymod.db");
        if (!plugin.getDataFolder().exists()) plugin.getDataFolder().mkdirs();
        connection = DriverManager.getConnection("jdbc:sqlite:" + dbFile.getAbsolutePath());
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS block_logs (id INTEGER PRIMARY KEY AUTOINCREMENT, player TEXT, action TEXT, material TEXT, world TEXT, x INT, y INT, z INT, time LONG)");
            stmt.execute("CREATE TABLE IF NOT EXISTS ranks (name TEXT PRIMARY KEY, prefix TEXT, permissions TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS economy (uuid TEXT PRIMARY KEY, balance DOUBLE)");
        }
    }

    public Connection getConnection() { return connection; }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
