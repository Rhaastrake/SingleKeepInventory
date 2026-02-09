package com.michelegarofalo.singlekeepinventory;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.EventPriority;

import java.util.List;

public class KeepListener implements Listener {
    private final Main plugin;

    public KeepListener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDeath(PlayerDeathEvent e) {
        List<String> uuids = plugin.getConfig().getStringList("keep-uuids");
        if (!uuids.contains(e.getEntity().getUniqueId().toString())) return;

        // Mantieni inventario e XP
        e.setKeepInventory(true);
        e.setKeepLevel(true);

        // Svuota drops per evitare che cadano gli oggetti
        e.getDrops().clear();
    }
}
