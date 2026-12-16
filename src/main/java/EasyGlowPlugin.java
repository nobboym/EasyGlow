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
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }
        if (!command.testPermission(player)) return true;
        if (args.length != 1) return false;

        String id = args[0];
        Material material =
                id.matches("(?:minecraft:)?[a-zA-Z0-9_]+") ? Material.matchMaterial(id) : null;
        if (material == null || !material.isItem() || material.isAir()) {
            player.sendMessage(ChatColor.RED + "Unknown item. Try /easyglow diamond.");
            return true;
        }

        ItemStack item = new ItemStack(material);
        item.editMeta(meta -> meta.setEnchantmentGlintOverride(true));
        if (!player.getInventory().addItem(item).isEmpty()) {
            player.sendMessage(ChatColor.RED + "Your inventory is full.");
            return true;
        }
        player.sendMessage(
                ChatColor.AQUA + "You received a glowing " + material.getKey().getKey() + "!");
        return true;
    }
}
