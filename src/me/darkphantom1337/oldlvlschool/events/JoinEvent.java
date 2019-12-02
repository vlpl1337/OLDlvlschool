package me.darkphantom1337.oldlvlschool.events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import me.darkphantom1337.oldlvlschool.Main;
import me.darkphantom1337.oldlvlschool.files.DataFile;

public class JoinEvent implements Listener {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public JoinEvent(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	@EventHandler
	public void onjoin(PlayerJoinEvent e) {
		if (!plugin.data.getDataFile().isSet("Education." + e.getPlayer().getName())) {
			DataFile.setEducation(e.getPlayer(), "§7Отсутсвует");
		}
		if (!DataFile.getDataFile().isSet("Levels." + e.getPlayer().getName() + ".PlayTime")) {
			DataFile.setNewLevel(e.getPlayer());
		}
	}

}
