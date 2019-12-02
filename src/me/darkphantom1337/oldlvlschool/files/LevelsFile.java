package me.darkphantom1337.oldlvlschool.files;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.oldlvlschool.Main;

public class LevelsFile {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public LevelsFile(Main plugin) {
		this.plugin = plugin;
	}

	public static FileConfiguration filecfg;
	public static File file;

	public void setupLevelFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "levels.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getLevelFile() {
		return filecfg;
	}

	public void saveLevelFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public static void reloadLevelFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getLevelFile().set("OLDlvlschool", " File: levels.yml || Author: DarkPhantom1337 || Key: DARK-ZNIKS-P1000");
		getLevelFile().set("Msg.LevelUP.Title", "");
		saveLevelFile();

	}
}
