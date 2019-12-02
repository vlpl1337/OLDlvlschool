package me.darkphantom1337.oldlvlschool.events;

import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChatEvent;

import me.darkphantom1337.oldlvlschool.Main;

@SuppressWarnings("deprecation")
public class ChatEvent implements Listener {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public ChatEvent(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	@EventHandler
	public void closeSendInExam(PlayerChatEvent e) {
		if (plugin.in_exam.isEmpty() == false) {
			for (UUID id : plugin.in_exam) {
				e.getRecipients().remove(Bukkit.getPlayer(id));
			}
			if (plugin.in_exam.contains(e.getPlayer().getUniqueId())) {
				e.setCancelled(true);
			}
		}
		// EducationCore.startExam(e.getPlayer());
	}

}
