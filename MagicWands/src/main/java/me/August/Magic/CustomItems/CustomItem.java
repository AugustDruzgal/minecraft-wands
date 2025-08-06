package me.August.Magic.CustomItems;

import org.bukkit.inventory.ItemStack;

public class CustomItem {
	
	private CustomItemBuilder builder = null;
	private ItemEffects effects = null;
	private int itemID = 0;
	private boolean registered = false;
	
	public CustomItem(CustomItemBuilder builder)
	{
		this.builder = builder;
	}

	public CustomItem(CustomItemBuilder builder, ItemEffects effects)
	{
		this.builder = builder;
		this.effects = effects;
	}
	
	public ItemStack getItem()
	{
		if (builder == null)
		{
			return null;
		}
		
		return builder.buildItem();
	}
	
	public CustomItemBuilder getBuilder()
	{
		return this.builder;
	}
	
	public int getItemID()
	{
		return this.itemID;
	}
	
	public CustomItem setItemID(int itemID)
	{
		this.itemID = itemID;
		this.builder.setItemID(itemID);
		return this;
	}
	
	public ItemEffects getItemEffects()
	{
		return this.effects;
	}
	
	public CustomItem setRegistered(boolean registered)
	{
		this.registered = registered;
		return this;
	}
	
	public boolean isRegistered()
	{
		return this.registered;
	}
}
