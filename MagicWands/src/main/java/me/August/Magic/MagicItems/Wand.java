package me.August.Magic.MagicItems;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import me.August.Magic.CustomItems.CustomItem;
import me.August.Magic.CustomItems.CustomItemBuilder;
import me.August.Magic.CustomItems.CustomItemManager;
import me.August.Magic.CustomItems.ItemEffects;
import net.kyori.adventure.text.format.TextColor;

public class Wand {
	
	private static CustomItem wand = null;
	
	public static void init()
	{
		CustomItemBuilder builder = new CustomItemBuilder()
				.setMaterial(Material.STICK)
				.setName("Magic Wand")
				.setNameColor(TextColor.color(100, 200, 255))
				.setEnchanted(true)
				.setUnbreakable(true);
		
		ItemEffects effects = new ItemEffects() {

			@Override
			public boolean onSelect(Player player) {
				player.sendMessage("Wand selected");
				return true;
			}

			@Override
			public boolean onLeft(Player player) {
				player.sendMessage("Wand left clicked");
				return true;
			}

			@Override
			public boolean onRight(Player player) {
				player.sendMessage("Wand right clicked");
				return true;
			}

			@Override
			public boolean onDrop(Player player) {
				player.sendMessage("Wand dropped");
				return true;
			}
			
		};
		
		wand = new CustomItem(builder, effects);
		
		CustomItemManager.addCustomItem(wand);
	}
	
	public static void giveWand(Player player)
	{
		ItemStack wandItem = wand.getItem();
		player.getInventory().addItem(wandItem);
	}
}
