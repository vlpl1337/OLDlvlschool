package me.darkphantom1337.oldlvlschool;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

import me.darkphantom1337.oldlvlschool.api.EducationAPI;
import me.darkphantom1337.oldlvlschool.api.LevelsAPI;
import me.darkphantom1337.oldlvlschool.commands.EducationCmd;
import me.darkphantom1337.oldlvlschool.commands.LevelsCmd;
import me.darkphantom1337.oldlvlschool.cores.EducationCore;
import me.darkphantom1337.oldlvlschool.cores.LevelsCore;
import me.darkphantom1337.oldlvlschool.events.ChatEvent;
import me.darkphantom1337.oldlvlschool.events.CommEvent;
import me.darkphantom1337.oldlvlschool.events.JoinEvent;
import me.darkphantom1337.oldlvlschool.files.DataFile;
import me.darkphantom1337.oldlvlschool.files.EducationFile;
import net.milkbowl.vault.economy.Economy;

public class Main extends JavaPlugin {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	public EducationFile cfg;
	public DataFile data;
	
	private static Economy econ = null;

//Образование
	public static List<UUID> in_exam = new ArrayList<UUID>(); 			// Те кто проходит экзамен
	public static Map<UUID, Boolean> in_answer = new HashMap<UUID, Boolean>(); // Те кто сейчас отвечают на вопрос
	public static Map<UUID, Boolean> ans_send = new HashMap<UUID, Boolean>();	//Отправлен ли вопрос ?
	public static Map<UUID, Integer> act_ans = new HashMap<UUID, Integer>();	//Текущий вопрос
	public static Map<UUID, Integer> ball = new HashMap<UUID, Integer>();	//Текущий балл за экзамен
	public static Map<UUID, Integer> time = new HashMap<UUID, Integer>();	//Пройденое время экзамена
	public static Map<UUID, Boolean> finaled = new HashMap<UUID, Boolean>();	//Завершен ли тест ?
	public static Map<UUID, List<Integer>> ans_ques = new HashMap<UUID, List<Integer>>();	//Чтобы не абузили баллы
	
	public void onEnable() {
		send("\n\n\n&aПлагин &eOLDlvlschool  &aуспешно включён!&e(v.1.0.1)\n         --> &eby DarkPhantom1337\n\n");
		loadFiles();
		setupEconomy();
		new EducationCore(this);
		new EducationAPI(this);
		EducationCore.startEducationCore();
		new LevelsCore(this);
		new LevelsAPI(this);
		LevelsCore.startLevelsCore();
		Bukkit.getPluginCommand("school").setExecutor(new EducationCmd(this));
		Bukkit.getPluginCommand("lvl").setExecutor(new LevelsCmd(this));
		Bukkit.getPluginManager().registerEvents(new JoinEvent(this), this);
		Bukkit.getPluginManager().registerEvents(new ChatEvent(this), this);
		Bukkit.getPluginManager().registerEvents(new CommEvent(this), this);

	}

	public void onDisable() {
		send("\n\n\n&cПлагин &eOLDlvlschool  &cуспешно включён!&e(v.1.0.1)\n         --> &eby DarkPhantom1337\n\n");
	}
	public static void send(String s) {
		Bukkit.getServer().getConsoleSender().sendMessage(s.replace("&", "§"));
	}

	@SuppressWarnings("static-access")
	public void loadFiles() {
		cfg = new EducationFile(this);
		data = new DataFile(this);
		cfg.setupConfigFile();
		data.setupDataFile();
		if (cfg.getConfigFile().isSet("OLDlvlschool")) {
			cfg.saveConfigFile();
		} else {
			cfg.firstFill();
		}
		if (data.getDataFile().isSet("OLDlvlschool")) {
			data.saveDataFile();
		} else {
			data.firstFill();
		}
	}
	
	private boolean setupEconomy() {
		if (getServer().getPluginManager().getPlugin("Vault") == null) {
			return false;
		}
		RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
		if (rsp == null) {
			return false;
		}
		econ = rsp.getProvider();
		return econ != null;
	}

	public static Economy getEconomy() {
		return econ;
	}

}
