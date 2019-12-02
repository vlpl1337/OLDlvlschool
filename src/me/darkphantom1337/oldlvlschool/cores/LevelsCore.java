package me.darkphantom1337.oldlvlschool.cores;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import me.darkphantom1337.oldlvlschool.Main;
import me.darkphantom1337.oldlvlschool.files.DataFile;

public class LevelsCore {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public LevelsCore(Main plugin) {
		this.plugin = plugin;
	}

	private static DataFile data;
	public static BukkitRunnable levels_core = null;

	@SuppressWarnings({ "static-access" })
	public static void startLevelsCore() {
		levels_core = new BukkitRunnable() {

			@SuppressWarnings("deprecation")
			@Override
			public void run() {
				for (Player p : Bukkit.getOnlinePlayers()) {
					String nick = p.getName();
					data.setPlayTime(nick, data.getPlayTime(nick) + 1);
					data.saveDataFile();
					if (data.getPlayTime(nick) == 30) {
						data.setPlayTime(nick, 0);
						data.setParts(nick, data.getParts(nick) + 1);
						data.saveDataFile();
					}
					if (data.getParts(nick) == data.getLevel(nick)) {
						data.setParts(nick, 0);
						data.setLevel(nick, data.getLevel(nick) + 1);
						data.saveDataFile();
						p.sendTitle("§aВы достигли нового уровня!",
								"§aДо следующего уровня осталось " + data.getParts(nick) + "/" + data.getLevel(nick));
					}
				}
			}
		};
		levels_core.runTaskTimerAsynchronously(plugin, 20, 20 * 60);
	}

}
