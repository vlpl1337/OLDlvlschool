package me.darkphantom1337.oldlvlschool.commands;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import me.darkphantom1337.oldlvlschool.Main;
import me.darkphantom1337.oldlvlschool.cores.EducationCore;
import me.darkphantom1337.oldlvlschool.files.DataFile;
import me.darkphantom1337.oldlvlschool.files.EducationFile;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

public class EducationCmd implements CommandExecutor {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public EducationCmd(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings({ "static-access", "deprecation" })
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length == 1 && sender instanceof Player) {
			Player p = (Player) sender;
			if (args[0].equalsIgnoreCase("invite")) {
				if (!(plugin.getEconomy().getBalance(p.getName()) < plugin.cfg.getConfigFile()
						.getInt("Education.Price"))) {
					plugin.getEconomy().bankDeposit(p.getName(), plugin.cfg.getConfigFile().getInt("Education.Price"));
					EducationCore.clearChat(p);
					p.sendMessage(plugin.cfg.getConfigFile().getString("Questions.Msg.Pay-YES").replace("%price%",
							"" + plugin.cfg.getConfigFile().getInt("Education.Price")));
					p.sendMessage(plugin.cfg.getConfigFile().getString("Questions.Msg.Welcome").replace("%time%",
							"" + plugin.cfg.getConfigFile().getInt("Questions.Time-In-Second")));
					try {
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
						p.teleport(
								new Location(p.getWorld(), plugin.cfg.getConfigFile().getInt("Questions.CabinetLoc.X"),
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
				} else {
					p.sendMessage(plugin.cfg.getConfigFile().getString("Questions.Msg.Pay-NO").replace("%price%",
							"" + plugin.cfg.getConfigFile().getInt("Education.Price")));
					return false;
				}
			}
			if (args[0].equalsIgnoreCase("reload") && p.hasPermission("oldlvlschool.reload")) {
				EducationFile.reloadConfigFile();
				p.sendMessage(ChatColor.GREEN + "Плагин успешно перезагружен");
				return true;
			}
		}
		if (args.length == 3) {
			if (args[0].equalsIgnoreCase("give") && sender.hasPermission("oldlvlschool.give")) {
				String nick = args[1];
				Integer num = Integer.parseInt(args[2]);
				if (num >= 0 && num <= 6) {
					DataFile.setEducation(Bukkit.getPlayer(nick), EducationCore.getEducation(num));
					sender.sendMessage(plugin.cfg.getConfigFile().getString("Questions.Msg.Give-YES"));
					return true;
				} else {
					sender.sendMessage(plugin.cfg.getConfigFile().getString("Questions.Msg.Give-NO"));
					return false;
				}
			}
		}
		if (args.length == 5) {
			if (args[0].equalsIgnoreCase("admin")) {
				if (args[1].equalsIgnoreCase("setanswer")) {
					String nick = args[2];
					Integer quest = Integer.parseInt(args[3]), answer = Integer.parseInt(args[4]);
					UUID id = Bukkit.getPlayer(nick).getUniqueId();
					plugin.act_ans.put(id, quest + 1);
					plugin.ans_send.put(id, false);
					List<Integer> ln = new ArrayList<Integer>();
					if (plugin.ans_ques.containsKey(id)) {
						ln = plugin.ans_ques.get(id);
						if (!plugin.ans_ques.get(id).contains(quest)) {
							plugin.ball.put(id, plugin.ball.get(id) + EducationCore.getBall(quest, answer));
						}
					} else {
						plugin.ball.put(id, plugin.ball.get(id) + EducationCore.getBall(quest, answer));
					}
					ln.add(quest);
					plugin.ans_ques.put(id, ln);
					((Player) sender).spigot().sendMessage(ChatMessageType.ACTION_BAR,
							new TextComponent("§aВы ответили на вопрос №" + quest + "!Ваш ответ: " + answer + "."));
					if (quest == EducationCore.getQuests()) {
						plugin.finaled.put(id, true);
					}
					return true;
				}
			}
		}
		return false;
	}

}
