package me.darkphantom1337.oldlvlschool.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import me.darkphantom1337.oldlvlschool.Main;
import me.darkphantom1337.oldlvlschool.files.DataFile;

public class LevelsCmd implements CommandExecutor {
	
	/*
	 * Author: DarkPhantom1337
	 * Key: DARK-ZNIKS-P1000
	 */

	@SuppressWarnings("unused")
	private static Main plugin;

	@SuppressWarnings("static-access")
	public LevelsCmd(Main plugin) {
		this.plugin = plugin;
	}

	String pr = "§e[LEVELS] ";

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length == 0 && sender instanceof Player) {
			sender.sendMessage(pr + "§aВаш уровень: §6" + DataFile.getLevel(sender.getName()));
			return false;
		}
		if (args.length == 1 && sender instanceof Player) {
			Player p = (Player) sender;
			if (args[0].equalsIgnoreCase("help") && p.hasPermission("levels.help")) {
				p.sendMessage(pr + "---------------------------------------------\n" + "§7 /lvl - §f версия плагина"
						+ "\n §7 /lvl give <nick> <lvl> - §f добавит к уровню игрока <lvl>"
						+ "\n §7 /lvl set <nick> <lvl> - §f установит игроку уровень <lvl>"
						+ "\n §7 /lvl drop <nick> - §f сбросит уровень игрока к 0/1" + "\n §7 /lvl help - §f помощь \n"
						+ pr + "---------------------------------------------\n");
				return true;
			}
		}
		if (args.length == 3 && sender instanceof Player) {
			Player p = (Player) sender;
			if (args[0].equalsIgnoreCase("give") && p.hasPermission("levels.give")) {
				String nick = args[1];
				Integer lvl = Integer.parseInt(args[2]);
				DataFile.setLevel(nick, DataFile.getLevel(nick) + lvl);
				p.sendMessage(pr + "§aВы добавили §6" + lvl + " §aуровня(ей) игроку §6" + nick + "\n"
						+ "§aТекущий уровень игрока: " + DataFile.getLevel(nick));
				return true;
			}
			if (args[0].equalsIgnoreCase("set") && p.hasPermission("levels.set")) {
				String nick = args[1];
				Integer lvl = Integer.parseInt(args[2]);
				DataFile.setLevel(nick, lvl);
				p.sendMessage(pr + "§aВы установили уровень §6" + lvl + " §aигроку §6" + nick + "\n"
						+ "§aТекущий уровень игрока: " + DataFile.getLevel(nick));
				return true;
			}
			p.sendMessage("§cТакой команды не существует либо у вас нет прав!");
			return false;
		}
		if (args.length == 2 && sender instanceof Player) {
			Player p = (Player) sender;
			if (args[0].equalsIgnoreCase("drop") && p.hasPermission("levels.drop")) {
				String nick = args[1];
				DataFile.setParts(nick, 0);
				DataFile.setLevel(nick, 1);
				p.sendMessage(pr + "§aВы сбросили уровень игроку §6" + nick + "\n" + "§aТекущий уровень игрока: "
						+ DataFile.getLevel(nick));
				return true;
			}
			p.sendMessage("§cТакой команды не существует либо у вас нет прав!");
			return false;
		}
		sender.sendMessage("§cТакой команды не существует либо у вас нет прав!");
		return false;
	}

}
