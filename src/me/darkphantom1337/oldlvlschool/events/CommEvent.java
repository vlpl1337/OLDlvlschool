package me.darkphantom1337.oldlvlschool.events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import me.darkphantom1337.oldlvlschool.Main;

public class CommEvent implements Listener {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public CommEvent(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	@EventHandler
	public void closeSendInExam(PlayerCommandPreprocessEvent e) {
		if (plugin.in_exam.isEmpty() == false) {
			if (plugin.in_exam.contains(e.getPlayer().getUniqueId())) {
				if (!e.getMessage().contains("/school admin setanswer"))
					e.setCancelled(true);
			}
		}
		// EducationCore.startExam(e.getPlayer());
	}

}
