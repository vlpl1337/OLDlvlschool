package me.darkphantom1337.oldlvlschool.files;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.oldlvlschool.Main;

public class EducationFile {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public EducationFile(Main plugin) {
		this.plugin = plugin;
	}

	public static FileConfiguration filecfg;
	public static File file;

	public void setupConfigFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "education.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getConfigFile() {
		return filecfg;
	}

	public void saveConfigFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public static void reloadConfigFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getConfigFile().set("OLDlvlschool", " File: config.yml || Author: DarkPhantom1337 || Key: DARK-ZNIKS-P1000");
		getConfigFile().set("Education.Price", 5000); // Общее количество вопросов
		getConfigFile().set("Education.MinBall", 0); // Общее количество вопросов
		getConfigFile().set("Education.MaxBall", 6); // Общее количество вопросов
		getConfigFile().set("Questions.Amount", 5); // Общее количество вопросов
		getConfigFile().set("Questions.Time-In-Second", 300); // Время теста
		getConfigFile().set("Questions.CabinetLoc.X", 100);
		getConfigFile().set("Questions.CabinetLoc.Y", 88);
		getConfigFile().set("Questions.CabinetLoc.Z", 100);
		getConfigFile().set("Questions.CabinetLoc.Yaw", 36);
		getConfigFile().set("Questions.CabinetLoc.Pitch", 36);
		getConfigFile().set("Questions.CabinetLoc.World", "world");
		getConfigFile().set("Questions.Education-List",
				Arrays.asList(new String[] { "missing", "school", "common", "average", "professional", "higher" }));
		getConfigFile().set("Questions.Education.missing.Name", "§7Отсутсвует");
		getConfigFile().set("Questions.Education.missing.Ball", 0);
		getConfigFile().set("Questions.Education.school.Name", "§7Школьное");
		getConfigFile().set("Questions.Education.school.Ball", 1);
		getConfigFile().set("Questions.Education.common.Name", "§7Общее");
		getConfigFile().set("Questions.Education.common.Ball", 2);
		getConfigFile().set("Questions.Education.average.Name", "§7Среднее");
		getConfigFile().set("Questions.Education.average.Ball", 3);
		getConfigFile().set("Questions.Education.professional.Name", "§7Профессиональное");
		getConfigFile().set("Questions.Education.professional.Ball", 4);
		getConfigFile().set("Questions.Education.higher.Name", "§7Высшее");
		getConfigFile().set("Questions.Education.higher.Ball", 5);
		getConfigFile().set("Questions.Msg.QuestHover", "%num%§aВыбери ответ ниже :-)");
		getConfigFile().set("Questions.Msg.AnswerHover", "%num%§aНажми на ответ чтобы ответить :)");
		getConfigFile().set("Questions.Msg.Pay-YES", "§eЦена экзамена: %price% . Деньги были списаны с вашего счета!");
		getConfigFile().set("Questions.Msg.Pay-NO",
				"§cНа вашем счету недостаточно средств для обучения! Цена обучения: %price%");
		getConfigFile().set("Questions.Msg.Give-YES", "§cВы успешно установили игроку образование!");
		getConfigFile().set("Questions.Msg.Give-NO", "§cТакого образования не существует :-)");

		getConfigFile().set("Questions.Msg.Welcome",
				"§a---{ Вы начали экзамен, у вас есть §e%time%§a м. на его прохождение! }---");
		getConfigFile().set("Questions.Msg.Final",
				"§aПоздравляю! Вы сдали тест ! Ваш бал: §e%ball%. Полученное образование §e%educ%.");
		// ---------------------------------------------------------------------------------------------------------------
		getConfigFile().set("Questions.1.Name", "§e[ВОПРОС] §6>>> Сколько будет 3*3 ?"); // Вопрос №1
		getConfigFile().set("Questions.1.Answers.Amount", 4); // Количество ответов в вопросе №1
		getConfigFile().set("Questions.1.Answers.Correct", "#3");// Номер правильного ответа
		getConfigFile().set("Questions.1.Answers.Ball", 1); // Сколько баллов будет начислено игроку за прав. ответ
		getConfigFile().set("Questions.1.Answers.#1", 33); // Ответ #1
		getConfigFile().set("Questions.1.Answers.#2", 6); // Ответ #2
		getConfigFile().set("Questions.1.Answers.#3", 9); // Ответ #3
		getConfigFile().set("Questions.1.Answers.#4", 3); // Ответ #4
		// ---------------------------------------------------------------------------------------------------------------
		getConfigFile().set("Questions.2.Name", "§e[ВОПРОС] §6>>> Сколько будет 5*5 ?"); // Вопрос №2
		getConfigFile().set("Questions.2.Answers.Amount", 4); // Количество ответов в вопросе №2
		getConfigFile().set("Questions.2.Answers.Correct", "#4");// Номер правильного ответа
		getConfigFile().set("Questions.2.Answers.Ball", 1); // Сколько баллов будет начислено игроку за прав. ответ
		getConfigFile().set("Questions.2.Answers.#1", 895); // Ответ #1
		getConfigFile().set("Questions.2.Answers.#2", 5); // Ответ #2
		getConfigFile().set("Questions.2.Answers.#3", 55); // Ответ #3
		getConfigFile().set("Questions.2.Answers.#4", "§cНет правильного ответа"); // Ответ #4
		// ---------------------------------------------------------------------------------------------------------------
		getConfigFile().set("Questions.3.Name", "§e[ВОПРОС] §6>>> Сколько будет 8*8 ?"); // Вопрос №3
		getConfigFile().set("Questions.3.Answers.Amount", 4); // Количество ответов в вопросе №3
		getConfigFile().set("Questions.3.Answers.Correct", "#1");// Номер правильного ответа
		getConfigFile().set("Questions.3.Answers.Ball", 1); // Сколько баллов будет начислено игроку за прав. ответ
		getConfigFile().set("Questions.3.Answers.#1", 64); // Ответ #1
		getConfigFile().set("Questions.3.Answers.#2", 88); // Ответ #2
		getConfigFile().set("Questions.3.Answers.#3", "§fХЗ"); // Ответ #3
		getConfigFile().set("Questions.3.Answers.#4", "§uНе знаю");// Ответ #4
		// ---------------------------------------------------------------------------------------------------------------
		getConfigFile().set("Questions.4.Name", "§e[ВОПРОС] §6>>> Что такое int ?"); // Вопрос №4
		getConfigFile().set("Questions.4.Answers.Amount", 2); // Количество ответов в вопросе №4
		getConfigFile().set("Questions.4.Answers.Correct", "#2");// Номер правильного ответа
		getConfigFile().set("Questions.4.Answers.Ball", 1); // Сколько баллов будет начислено игроку за прав. ответ
		getConfigFile().set("Questions.4.Answers.#1", "Латинские буквы");// Ответ #1
		getConfigFile().set("Questions.4.Answers.#2", "Тип данных");// Ответ #2
		// ---------------------------------------------------------------------------------------------------------------
		getConfigFile().set("Questions.5.Name", "§e[ВОПРОС] §6>>> Какой сейчас год ?"); // Вопрос №5
		getConfigFile().set("Questions.5.Answers.Amount", 3); // Количество ответов в вопросе №5
		getConfigFile().set("Questions.5.Answers.Correct", "#3");// Номер правильного ответа
		getConfigFile().set("Questions.5.Answers.Ball", 1); // Сколько баллов будет начислено игроку за прав. ответ
		getConfigFile().set("Questions.5.Answers.#1", "Хех, конечно же 2001");// Ответ #1
		getConfigFile().set("Questions.5.Answers.#2", 1995);// Ответ #2
		getConfigFile().set("Questions.5.Answers.#3", "Ну, допустим 2019");// Ответ #2
		saveConfigFile();

	}
}
