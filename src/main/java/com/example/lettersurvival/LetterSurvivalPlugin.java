package com.example.lettersurvival;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LetterSurvivalPlugin extends JavaPlugin implements CommandExecutor, TabCompleter {

    private ChallengeManager challengeManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.challengeManager = new ChallengeManager(this);

        Bukkit.getPluginManager().registerEvents(challengeManager, this);

        if (getCommand("lettersurvival") != null) {
            getCommand("lettersurvival").setExecutor(this);
            getCommand("lettersurvival").setTabCompleter(this);
        }

        getLogger().info("LetterSurvival v2.3.0 (Paper 1.21.11) enabled!");
    }

    @Override
    public void onDisable() {
        if (challengeManager != null) {
            challengeManager.shutdown();
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ChatColor.GOLD + "Usage: /" + label + " <join|start|stop|spin|reload>");
            return true;
        }

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "join":
                if (!(sender instanceof Player player)) {
                    sender.sendMessage(ChatColor.RED + "Only players can join a team.");
                    return true;
                }
                if (!sender.hasPermission("lettersurvival.join")) {
                    sender.sendMessage(ChatColor.RED + "You do not have permission to join a team.");
                    return true;
                }
                if (args.length < 2) {
                    sender.sendMessage(ChatColor.GOLD + "Usage: /" + label + " join <red|blue|black|white>");
                    return true;
                }
                ChallengeManager.GameTeam team = ChallengeManager.GameTeam.fromString(args[1]);
                if (team == null) {
                    sender.sendMessage(ChatColor.RED + "Invalid team! Choose: red, blue, black, or white.");
                    return true;
                }
                challengeManager.joinTeam(player, team);
                break;

            case "start":
                if (!sender.hasPermission("lettersurvival.start")) {
                    sender.sendMessage(ChatColor.RED + "You do not have permission to start LetterSurvival.");
                    return true;
                }
                if (challengeManager.isRunning()) {
                    sender.sendMessage(ChatColor.YELLOW + "LetterSurvival is already running!");
                } else {
                    challengeManager.startLoop();
                    Bukkit.broadcastMessage(ChatColor.GREEN + "LetterSurvival started! Countdown has begun.");
                }
                break;

            case "stop":
                if (!sender.hasPermission("lettersurvival.admin")) {
                    sender.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
                    return true;
                }
                if (!challengeManager.isRunning()) {
                    sender.sendMessage(ChatColor.YELLOW + "LetterSurvival is not running.");
                } else {
                    challengeManager.stopLoop();
                    Bukkit.broadcastMessage(ChatColor.RED + "LetterSurvival stopped.");
                }
                break;

            case "spin":
                if (!sender.hasPermission("lettersurvival.admin")) {
                    sender.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
                    return true;
                }
                challengeManager.triggerSingleRound();
                sender.sendMessage(ChatColor.AQUA + "Triggered a single LetterSurvival round.");
                break;

            case "reload":
                if (!sender.hasPermission("lettersurvival.admin")) {
                    sender.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
                    return true;
                }
                reloadConfig();
                challengeManager.reloadSettings();
                sender.sendMessage(ChatColor.GREEN + "LetterSurvival configuration reloaded.");
                break;

            default:
                sender.sendMessage(ChatColor.GOLD + "Usage: /" + label + " <join|start|stop|spin|reload>");
                break;
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            List<String> options = new ArrayList<>();
            if (sender.hasPermission("lettersurvival.join")) {
                options.add("join");
            }
            if (sender.hasPermission("lettersurvival.start")) {
                options.add("start");
            }
            if (sender.hasPermission("lettersurvival.admin")) {
                options.add("stop");
                options.add("spin");
                options.add("reload");
            }
            String prefix = args[0].toLowerCase();
            List<String> matches = new ArrayList<>();
            for (String opt : options) {
                if (opt.startsWith(prefix)) {
                    matches.add(opt);
                }
            }
            return matches;
        }

        if (args.length == 2 && args[0].equalsIgnoreCase("join") && sender.hasPermission("lettersurvival.join")) {
            List<String> teams = Arrays.asList("red", "blue", "black", "white");
            String prefix = args[1].toLowerCase();
            List<String> matches = new ArrayList<>();
            for (String t : teams) {
                if (t.startsWith(prefix)) {
                    matches.add(t);
                }
            }
            return matches;
        }

        return Collections.emptyList();
    }
}
