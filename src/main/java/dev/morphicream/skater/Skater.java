package dev.morphicream.skater;

import dev.morphicream.skater.events.SkateEvent;
import org.bukkit.Bukkit;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Vector;

import java.util.*;

public final class Skater extends JavaPlugin {

    public final Map<UUID, BukkitTask> skatingTasks = new HashMap<>();
    public static Skater instance;

    @Override
    public void onEnable() {
        instance = this;
        getServer().getPluginManager().registerEvents(new SkateEvent(), this);
    }

    @Override
    public void onDisable() {
        // Clean up tasks
        skatingTasks.values().forEach(BukkitTask::cancel);
        skatingTasks.clear();
    }

    public static Skater getInstance() {
        return instance;
    }

}


