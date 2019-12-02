package me.darkphantom1337.oldlvlschool.cores;

import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import me.darkphantom1337.oldlvlschool.Main;
import me.darkphantom1337.oldlvlschool.files.DataFile;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;

@SuppressWarnings({ "static-access" })
public class EducationCore {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	public EducationCore(Main plugin) {
		this.plugin = plugin;
	}

	public static BukkitRunnable education_core;

	public static void startEducationCore() {
		Integer quests = plugin.cfg.getConfigFile().getInt("Questions.Amount");
		education_core = new BukkitRunnable() {

			@SuppressWarnings("deprecation")
			@Override
			public void run() {
				if (plugin.in_exam.isEmpty() == false) {
					for (UUID id : plugin.in_exam) {
						Player p = Bukkit.getPlayer(id);
						if (plugin.finaled.get(id) == true) {
							plugin.in_exam.remove(id);
							p.sendMessage(plugin.cfg.getConfigFile().getString("Questions.Msg.Final")
									.replace("%ball%", "" + plugin.ball.get(id))
									.replace("%educ%", getEducation(plugin.ball.get(id))));
							p.sendTitle("§aПоздравляю! Вы сдали тест ! Ваш бал: §e" + plugin.ball.get(id),
									"Полученное образование §e" + getEducation(plugin.ball.get(id)));
							DataFile.setEducation(p, getEducation(plugin.ball.get(id)));
							return;
						}
						if (plugin.time.get(id) == plugin.cfg.getConfigFile().getInt("Questions.Time-In-Second")) {
							clearChat(p);
							plugin.finaled.put(id, true);
							return;
						} else {
							if (plugin.time.get(id) == plugin.cfg.getConfigFile().getInt("Questions.Time-In-Second")
									/ 2) {
								p.sendMessage("§eВнимание у вас осталось: "
										+ plugin.cfg.getConfigFile().getInt("Questions.Time-In-Second") / 60);
							}
							if (plugin.time.get(id) == 60) {
								p.sendMessage("§eВнимание у вас осталась 1 минута на сдачу экзамена!");
							}
							plugin.time.put(id, plugin.time.get(id) + 1);
						}
						for (int i = 1; i <= quests; i++)
							if (plugin.act_ans.get(id) == i && plugin.ans_send.get(id) == false) {
								if (plugin.ans_ques.containsKey(id)) {
									if (plugin.ans_ques.get(id).contains(plugin.act_ans.get(id))) {
										return;
									}
								}
								TextComponent quest = new TextComponent(getQuest(i));
								quest.setBold(true);
								quest.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
										new ComponentBuilder(getMsg("Questions.Msg.QuestHover")).create()));
								p.spigot().sendMessage(quest);
								for (int a = 1; a <= getAnswers(i); a++) {
									TextComponent answer = new TextComponent("§f" + a + ". " + getAnswer(i, a));
									answer.setItalic(true);
									answer.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
											new ComponentBuilder(a + ". " + getMsg("Questions.Msg.AnswerHover"))
													.create()));
									answer.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,
											"/school admin setanswer " + p.getName() + " " + i + " " + a));
									p.spigot().sendMessage(answer);
								}
								plugin.ans_send.put(id, true);
							}
					}
				}
			}
		};
		education_core.runTaskTimerAsynchronously(plugin, 20, 20);
	}

	public static Integer getBall(int quest, int answer) {
		String correct = getCorrect(quest);
		if (correct.equals("#" + answer)) {
			return getQBall(quest);
		} else {
			return 0;
		}
	}

	public static void clearChat(Player p) {
		for (int i = 0; i < 100; i++)
			p.sendMessage("");
	}

	public static String getMsg(String s) {
		return plugin.cfg.getConfigFile().getString(s);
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

	public static String getEducation(int ball) {
		String educ = "§cНе определено";
		for (String s : plugin.cfg.getConfigFile().getStringList("Questions.Education-List")) {
			if (plugin.cfg.getConfigFile().getInt("Questions.Education." + s + ".Ball") == ball) {
				educ = plugin.cfg.getConfigFile().getString("Questions.Education." + s + ".Name");
			}
		}
		return educ;
	}
}
