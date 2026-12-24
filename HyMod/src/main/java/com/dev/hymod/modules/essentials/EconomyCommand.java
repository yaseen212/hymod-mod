package com.dev.hymod.modules.essentials;

import com.dev.hymod.Main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class EconomyCommand implements CommandExecutor {
    private final Main plugin;
    private final EconomyManager economy;

    public EconomyCommand(Main plugin, EconomyManager economy) {
        this.plugin = plugin;
        this.economy = economy;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player p)) {
                sender.sendMessage("§cاستخدم: /hy <give|take|set> <player> <amount>");
                return true;
            }
            double bal = economy.getBalance(p.getUniqueId());
            p.sendMessage("§b[HyMod] §fرصيدك الحالي: §6" + economy.format(bal));
            return true;
        }

        if (args[0].equalsIgnoreCase("pay")) {
            if (!(sender instanceof Player p)) return true;
            if (args.length < 3) {
                p.sendMessage("§cاستخدم: /hy pay <player> <amount>");
                return true;
            }
            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                p.sendMessage("§cاللاعب غير متصل!");
                return true;
            }
            try {
                double amount = Double.parseDouble(args[2]);
                if (amount <= 0) {
                    p.sendMessage("§cأدخل مبلغاً صحيحاً أكبر من 0.");
                    return true;
                }
                if (economy.removeBalance(p.getUniqueId(), amount)) {
                    economy.addBalance(target.getUniqueId(), amount);
                    p.sendMessage("§aتم تحويل §6" + economy.format(amount) + " §aإلى §e" + target.getName());
                    target.sendMessage("§aاستلمت §6" + economy.format(amount) + " §aمن §e" + p.getName());
                } else {
                    p.sendMessage("§cرصيدك من §6" + economy.getCurrencyName() + " §cغير كافٍ!");
                }
            } catch (NumberFormatException e) {
                p.sendMessage("§cالمبلغ يجب أن يكون رقماً!");
            }
            return true;
        }

        if (!sender.hasPermission("hymod.admin.economy")) {
            sender.sendMessage("§cليس لديك صلاحية لإدارة عملات " + economy.getCurrencyName());
            return true;
        }

        if (args.length < 3) {
            sender.sendMessage("§eاستخدامات /hy: pay | give | take | set <player> <amount>");
            return true;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage("§cاللاعب غير متصل!");
            return true;
        }

        double amount;
        try {
            amount = Double.parseDouble(args[2]);
        } catch (NumberFormatException e) {
            sender.sendMessage("§cالمبلغ يجب أن يكون رقماً!");
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "give" -> {
                economy.addBalance(target.getUniqueId(), amount);
                sender.sendMessage("§aتم إضافة §6" + economy.format(amount) + " §aإلى حساب §e" + target.getName());
                target.sendMessage("§aتم إضافة §6" + economy.format(amount) + " §aإلى رصيدك!");
            }
            case "take" -> {
                economy.removeBalance(target.getUniqueId(), amount);
                sender.sendMessage("§aتم خصم §6" + economy.format(amount) + " §aمن حساب §e" + target.getName());
            }
            case "set" -> {
                economy.setBalance(target.getUniqueId(), amount);
                sender.sendMessage("§aتم تعيين رصيد §e" + target.getName() + " §aإلى §6" + economy.format(amount));
            }
            default -> sender.sendMessage("§cأمر غير معروف.");
        }
        return true;
    }
}
