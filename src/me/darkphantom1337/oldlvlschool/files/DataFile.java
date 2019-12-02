package me.darkphantom1337.oldlvlschool.files;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import me.darkphantom1337.oldlvlschool.Main;

public class DataFile {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public DataFile(Main plugin) {
		this.plugin = plugin;
	}

	public static FileConfiguration filecfg;
	public static File file;

	public void setupDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getDataFile() {
		return filecfg;
	}

	public static void saveDataFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadDataFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getDataFile().set("OLDlvlschool", " File: data.yml || Author: DarkPhantom1337 || Key: DARK-ZNIKS-P1000");
		saveDataFile();
	}

	public static void setEducation(Player p, String education) {
		getDataFile().set("Education." + p.getName(), education);
		saveDataFile();
	}

	public static void setNewLevel(Player p) {
		String nick = p.getName();
		setPlayTime(nick, 0);
		setParts(nick, 0);
		setLevel(nick, 1);
		saveDataFile();
	}

	public static int getLevel(String nickname) {
		return getDataFile().getInt("Levels." + nickname + ".Level");
	}

	public static void setLevel(String nick, Integer level) {
		getDataFile().set("Levels." + nick + ".Level", level);
		saveDataFile();
	}

	public static int getParts(String nick) {
		return getDataFile().getInt("Levels." + nick + ".Parts");
	}

	public static void setParts(String nick, Integer minute) {
		getDataFile().set("Levels." + nick + ".Parts", minute);
		saveDataFile();
	}

	public static int getPlayTime(String nick) {
		return getDataFile().getInt("Levels." + nick + ".PlayTime");
	}

	public static void setPlayTime(String nick, Integer minute) {
		getDataFile().set("Levels." + nick + ".PlayTime", minute);
		saveDataFile();
	}

}
