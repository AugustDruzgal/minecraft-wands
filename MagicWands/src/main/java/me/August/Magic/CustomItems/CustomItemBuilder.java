package me.August.Magic.CustomItems;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import me.August.Magic.Main;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;

public class CustomItemBuilder {
	
	private Material material = Material.GRASS_BLOCK;
	private String name = "Item";
	private TextColor nameColor = TextColor.color(255, 200, 100);
	private boolean enchanted = false;
	private boolean unbreakable = true;
	private int itemID = -1;
	
	public CustomItemBuilder()
	{
		
	}
	
	public ItemStack buildItem()
	{
		ItemStack item = new ItemStack(material);
		ItemMeta meta = item.getItemMeta();
		PersistentDataContainer data = meta.getPersistentDataContainer();
		
		Component displayName = Component.text(name);
		displayName = displayName.color(nameColor);
		meta.displayName(displayName);
		
		meta.setUnbreakable(unbreakable);
		
		data.set(new NamespacedKey(Main.getPlugin(), "ItemID"), PersistentDataType.INTEGER, Integer.valueOf(itemID));
		
		item.setItemMeta(meta);
		
		return item;
	}
	
	public CustomItemBuilder setMaterial(Material material)
	{
		this.material = material;
		return this;
	}
	
	public Material getMaterial()
	{
		return this.material;
	}
	
	public CustomItemBuilder setName(String name)
	{
		this.name = name;
		return this;
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public CustomItemBuilder setNameColor(TextColor nameColor)
	{
		this.nameColor = nameColor;
		return this;
	}
	
	public TextColor getNameColor()
	{
		return this.nameColor;
	}
	
	public CustomItemBuilder setEnchanted(boolean enchanted)
	{
		this.enchanted = enchanted;
		return this;
	}
	
	public boolean getEnchanted()
	{
		return this.enchanted;
	}
	
	public CustomItemBuilder setUnbreakable(boolean unbreakable)
	{
		this.unbreakable = unbreakable;
		return this;
	}
	
	public boolean getUnbreakable()
	{
		return this.unbreakable;
	}
	
	public CustomItemBuilder setItemID(int itemID)
	{
		this.itemID = itemID;
		return this;
	}
	
	public int getItemID()
	{
		return this.itemID;
	}
}
