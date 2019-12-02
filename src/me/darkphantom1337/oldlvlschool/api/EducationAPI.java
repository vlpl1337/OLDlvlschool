package me.darkphantom1337.oldlvlschool.api;

import org.bukkit.Bukkit;

import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import me.darkphantom1337.oldlvlschool.Main;
import me.darkphantom1337.oldlvlschool.cores.EducationCore;
import me.darkphantom1337.oldlvlschool.files.DataFile;
import me.darkphantom1337.oldlvlschool.files.EducationFile;

@SuppressWarnings("static-access")
public class EducationAPI {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	public EducationAPI(Main plugin) {
		this.plugin = plugin;
	}

	public static String getEducation(Player p) {
		if (DataFile.getDataFile().isSet("Education." + p.getName())) {
			return DataFile.getDataFile().getString("Education." + p.getName());
		} else {
			return "Не определено";
		}
	}

	public static boolean setEducation(Player p, Integer ball) {
		try {
			DataFile.setEducation(p, EducationCore.getEducation(ball));
			return true;
		} catch (Exception e) {
			plugin.getLogger().severe("---->>>>> ERROR -  METHOD  setEducation(Player,Integer) - ERROR <<<<<---- ");
			return false;
		}
	}

	public static boolean startExam(Player p) {
		try {
			p.sendMessage(plugin.cfg.getConfigFile().getString("Questions.Msg.Welcome").replace("%time%",
					"" + plugin.cfg.getConfigFile().getInt("Questions.Time-In-Second")));
			try {
				EducationCore.clearChat(p);
				p.teleport(new Location(
						Bukkit.getWorld(plugin.cfg.getConfigFile().getString("Questions.CabinetLoc.World")),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.X"),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.Y"),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.Z"),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.Yaw"),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.Pitch")));
			} catch (Exception e) {
				plugin.getLogger().info(
						"Мир который указан в конфиге НЕ СУЩЕСТВУЕТ, Игрок телепортирован в мир где он находился");
				p.teleport(new Location(p.getWorld(), plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.X"),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.Y"),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.Z"),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.Yaw"),
						plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.Pitch")));
			}
			plugin.act_ans.put(p.getUniqueId(), 1);
			plugin.ans_send.put(p.getUniqueId(), false);
			plugin.in_exam.add(p.getUniqueId());
			plugin.ball.put(p.getUniqueId(), 0);
			plugin.time.put(p.getUniqueId(), 0);
			plugin.finaled.put(p.getUniqueId(), false);
			return true;
		} catch (Exception e) {
			plugin.getLogger().severe("---->>>>> ERROR -  METHOD  startExam(Player) - ERROR <<<<<---- ");
			return false;
		}
	}

	public static boolean clearChat(Player p) {
		try {
			EducationCore.clearChat(p);
			return true;
		} catch (Exception e) {
			plugin.getLogger().severe("---->>>>> ERROR -  METHOD  clearChat(Player) - ERROR <<<<<---- ");
			return false;
		}
	}

	public static boolean inExam(Player p) {
		try {
			if (plugin.in_exam.contains(p.getUniqueId())) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			plugin.getLogger().severe("---->>>>> ERROR -  METHOD  inExam(Player) - ERROR <<<<<---- ");
			return false;
		}
	}

	public static String getQuest(int num) {
		return plugin.cfg.getConfigFile().getString("Questions." + num + ".Name");
	}

	public static Integer getQuests() {
		return plugin.cfg.getConfigFile().getInt("Questions.Amount");
	}

	public static Integer getQBall(int quest) {
		return plugin.cfg.getConfigFile().getInt("Questions." + quest + ".Answers.Ball");
	}

	public static String getAnswer(int quest, int answer) {
		return plugin.cfg.getConfigFile().getString("Questions." + quest + ".Answers.#" + answer);
	}

	public static Integer getAnswers(int num) {
		return plugin.cfg.getConfigFile().getInt("Questions." + num + ".Answers.Amount");
	}

	public static String getCorrect(int quest) {
		return plugin.cfg.getConfigFile().getString("Questions." + quest + ".Answers.Correct");
	}

	public static FileConfiguration getDataFile() {
		return DataFile.getDataFile();
	}

	public FileConfiguration getEducationFile() {
		return EducationFile.getConfigFile();
	}

	public static BukkitRunnable getEducationCoreRunnable() {
		return EducationCore.education_core;
	}
}
