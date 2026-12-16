import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class EasyGlowPlugin extends JavaPlugin {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.testPermission(sender)) return true;
        Player player;
        if (args.length == 1 && sender instanceof Player self) {
            player = self;
        } else if (args.length == 3 && args[0].equalsIgnoreCase("give")) {
            if (!sender.hasPermission("easyglow.give.others")) {
                sender.sendMessage(ChatColor.RED + "You cannot give items to another player.");
                return true;
            }
            player = getServer().getPlayerExact(args[1]);
            if (player == null) {
                sender.sendMessage(ChatColor.RED + "Player not found.");
                return true;
            }
        } else return false;

        String id = args[args.length - 1];
        Material material =
                id.matches("(?:minecraft:)?[a-zA-Z0-9_]+") ? Material.matchMaterial(id) : null;
        if (material == null || !material.isItem() || material.isAir()) {
            sender.sendMessage(ChatColor.RED + "Unknown item. Try /easyglow diamond.");
            return true;
        }

        ItemStack item = new ItemStack(material);
        item.editMeta(meta -> meta.setEnchantmentGlintOverride(true));
        if (!player.getInventory().addItem(item).isEmpty()) {
            sender.sendMessage(ChatColor.RED + player.getName() + " has a full inventory.");
            return true;
        }
        if (!sender.equals(player))
            sender.sendMessage(
                    "Gave a glowing "
                            + material.getKey().getKey()
                            + " to "
                            + player.getName()
                            + ".");
        player.sendMessage(
                ChatColor.AQUA + "You received a glowing " + material.getKey().getKey() + "!");
        return true;
    }
}
