package me.August.Magic;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import me.August.Magic.CustomItems.CustomItemManager;
import me.August.Magic.MagicItems.Wand;

public class EventListener implements Listener{
	
	public static void init(Plugin plugin)
	{
		Bukkit.getPluginManager().registerEvents(new EventListener(), plugin);
	}
	
	@EventHandler
	public void playerJoinEvent(PlayerJoinEvent e)
	{
		Wand.giveWand(e.getPlayer());
	}
	
	@EventHandler
	public void playerInteractEvent(PlayerInteractEvent e)
	{
		Player player = e.getPlayer();
		ItemStack item = e.getItem();
		
		switch (e.getAction())
		{
		case LEFT_CLICK_BLOCK:
		case LEFT_CLICK_AIR:
		    e.setCancelled(CustomItemManager.onLeft(player, item));
		    break;
		    
		case RIGHT_CLICK_BLOCK:
		case RIGHT_CLICK_AIR:
		    e.setCancelled(CustomItemManager.onRight(player, item));
		    break;
		    
		default:
			break;
		}
	}

	@EventHandler
	public void playerInteractAtEntityEvent(PlayerInteractAtEntityEvent e)
	{
		Player player = e.getPlayer();
		ItemStack item = player.getInventory().getItem(e.getHand());
		
		e.setCancelled(CustomItemManager.onRight(player, item));
	}
}
