package me.darkphantom1337.oldlvlschool.api;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import me.darkphantom1337.oldlvlschool.Main;
import me.darkphantom1337.oldlvlschool.cores.LevelsCore;
import me.darkphantom1337.oldlvlschool.files.DataFile;

@SuppressWarnings("static-access")
public class LevelsAPI {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	@SuppressWarnings("unused")
	private static Main plugin;

	public LevelsAPI(Main plugin) {
		this.plugin = plugin;
	}

	private static DataFile d;

	public static void setNewLevel(Player p) {
		d.getDataFile().set("Levels." + p.getName() + ".PlayTime", 0);
		d.getDataFile().set("Levels." + p.getName() + ".Parts", 0);
		d.getDataFile().set("Levels." + p.getName() + ".Level", 1);
		d.saveDataFile();
	}

	public static int getLevel(String nickname) {
		return d.getDataFile().getInt("Levels." + nickname + ".Level");
	}

	public static void setLevel(String nick, Integer level) {
		d.getDataFile().set("Levels." + nick + ".Level", level);
		d.saveDataFile();
	}

	public static int getParts(String nick) {
		return d.getDataFile().getInt("Levels." + nick + ".Parts");
	}

	public static void setParts(String nick, Integer minute) {
		d.getDataFile().set("Levels." + nick + ".Parts", minute);
		d.saveDataFile();
	}

	public static int getPlayTime(String nick) {
		return d.getDataFile().getInt("Levels." + nick + ".PlayTime");
	}

	public static void setPlayTime(String nick, Integer minute) {
		d.getDataFile().set("Levels." + nick + ".PlayTime", minute);
		d.saveDataFile();
	}

	public static BukkitRunnable getLevelsCoreRunnable() {
		return LevelsCore.levels_core;
	}

}
