package me.Penguin17.enchantmentPlugin_Cuz_Im_Bad_At_Skript;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collection;
import java.util.Random;

public final class EnchantmentPlugin_Cuz_Im_Bad_At_Skript extends JavaPlugin implements Listener {

    private final Random random = new Random();

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("EnchantmentPlugin_Cuz_Im_Bad_At_Skript has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("EnchantmentPlugin_Cuz_Im_Bad_At_Skript has been disabled!");
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        ItemStack tool = event.getPlayer().getInventory().getItemInMainHand();
        if (tool == null) return;

        Enchantment fortune = Enchantment.getByName("LOOT_BONUS_BLOCKS");
        if (fortune == null) return;

        if (!tool.containsEnchantment(fortune)) return;

        int fortuneLevel = tool.getEnchantmentLevel(fortune);
        if (fortuneLevel <= 0) return;

        // Cancel the normal drops
        event.setDropItems(false);

        // Get what the block would normally drop
        Collection<ItemStack> drops = event.getBlock().getDrops(tool);

        for (ItemStack drop : drops) {
            int amount = drop.getAmount();

            // Multiply drop amount by fortune logic
            int extra = getExtraDrops(fortuneLevel, amount);
            drop.setAmount(amount + extra);

            event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(), drop);
        }
    }

    private int getExtraDrops(int fortuneLevel, int baseAmount) {
        // Vanilla-style: each item has a chance to drop extra based on fortune
        int extra = 0;
        for (int i = 0; i < baseAmount; i++) {
            extra += random.nextInt(fortuneLevel + 1);
        }
        return extra;
    }
}
