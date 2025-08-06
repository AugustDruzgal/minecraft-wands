package me.August.Magic.CustomItems;

import org.bukkit.entity.Player;

public abstract class ItemEffects {
	
	// Return true if there is an effect
	
	public abstract boolean onSelect(Player player);
	public abstract boolean onLeft(Player player);
	public abstract boolean onRight(Player player);
	public abstract boolean onDrop(Player player);
	
}
