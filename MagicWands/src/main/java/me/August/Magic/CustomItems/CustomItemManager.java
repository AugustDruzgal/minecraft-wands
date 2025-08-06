package me.August.Magic.CustomItems;

import java.util.ArrayList;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import me.August.Magic.Main;

public class CustomItemManager {
	
	private static ArrayList<CustomItem> customItems = new ArrayList<>();
	
	public static void init()
	{

	}
	
	public static void addCustomItem(CustomItem customItem)
	{
		customItem.setItemID(customItems.size());
		customItem.setRegistered(true);
		customItems.add(customItem);
	}
	
	public static boolean onSelect(Player player, ItemStack item)
	{
		int itemID = getItemID(item);
		
		if (itemID == -1)
			return false;
		
		return customItems.get(itemID).getItemEffects().onSelect(player);
	}
	
	public static boolean onLeft(Player player, ItemStack item)
	{
		int itemID = getItemID(item);
		
		if (itemID == -1)
			return false;
		
		return customItems.get(itemID).getItemEffects().onLeft(player);
	}
	
	public static boolean onRight(Player player, ItemStack item)
	{
		int itemID = getItemID(item);
		
		if (itemID == -1)
			return false;
		
		return customItems.get(itemID).getItemEffects().onRight(player);
	}
	
	public static boolean onDrop(Player player, ItemStack item)
	{
		int itemID = getItemID(item);
		
		if (itemID == -1)
			return false;
		
		return customItems.get(itemID).getItemEffects().onDrop(player);
	}
	
	private static int getItemID(ItemStack item)
	{
		ItemMeta meta = item.getItemMeta();
		PersistentDataContainer data = meta.getPersistentDataContainer();
		
		// TODO: change namespaced key to a global key instead of instantiating it
		Integer itemID = data.get(new NamespacedKey(Main.getPlugin(), "ItemID"), PersistentDataType.INTEGER);
		
		if (itemID == null)
		{
			return -1;
		}
		
		return itemID.intValue();
	}
}
