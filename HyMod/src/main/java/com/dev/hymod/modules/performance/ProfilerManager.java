package com.dev.hymod.modules.performance;

import org.bukkit.Bukkit;

public class ProfilerManager {
    public static double getCurrentTPS() { return Bukkit.getTPS()[0]; }
    public static String getMemoryUsage() {
        Runtime r = Runtime.getRuntime();
        long used = (r.totalMemory() - r.freeMemory()) / (1024 * 1024);
        long max = r.maxMemory() / (1024 * 1024);
        return used + "MB / " + max + "MB";
    }
}
