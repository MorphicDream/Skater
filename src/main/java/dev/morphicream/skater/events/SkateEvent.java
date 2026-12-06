package dev.morphicream.skater.events;

import dev.morphicream.skater.Skater;
import org.bukkit.Bukkit;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Vector;

import java.util.UUID;

public class SkateEvent implements Listener {

    @EventHandler
    public void onSneakToggle(PlayerToggleSneakEvent event) {
        Player player = event.getPlayer();
        UUID id = player.getUniqueId();

        if (event.isSneaking() &&
                player.getLocation().getBlock().getRelative(BlockFace.DOWN).getType().name().contains("ICE")) {

            BukkitTask task = Bukkit.getScheduler().runTaskTimer(Skater.getInstance(), () -> {
                if (!player.isOnline() || !player.isSneaking()) return;
                if(player.getLocation().getBlock().getRelative(BlockFace.DOWN).getType().name().contains("ICE")) {
                    Vector direction = player.getLocation().getDirection().normalize().multiply(0.4); // adjust strength
                    player.setVelocity(direction);
                    createSkateParticles(player);
                }
            }, 0L, 2L); // every 2 ticks

            Skater.getInstance().skatingTasks.put(id, task);

        } else {
            BukkitTask task = Skater.getInstance().skatingTasks.remove(id);
            if (task != null) task.cancel();
        }
    }

    private void createSkateParticles(Player player) {
        player.spawnParticle(Particle.SNOWFLAKE,
                player.getLocation().add(0,0.1,0),
                2,
                .1,0.0,0.1,
                0);
    }
}
