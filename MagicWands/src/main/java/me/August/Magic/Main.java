package me.August.Magic;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import me.August.Magic.CustomItems.CustomItemManager;
import me.August.Magic.MagicItems.Wand;

public class Main extends JavaPlugin {
	
	private static Plugin plugin = null;
	
	public static void setPlugin(Plugin plugin)
	{
		Main.plugin = plugin;
	}
	
	public static Plugin getPlugin()
	{
		return Main.plugin;
	}
	
	@Override
	public void onEnable()
	{
		Main.setPlugin(this);
		CustomItemManager.init();
		Wand.init();
		EventListener.init(this);
		Bukkit.getLogger().info("Wands enabled");
	}
	
	@Override
	public void onDisable()
	{
		Bukkit.getLogger().info("Wands disabled");
	}

}
