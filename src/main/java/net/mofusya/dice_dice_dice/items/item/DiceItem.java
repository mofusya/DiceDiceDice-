package net.mofusya.dice_dice_dice.items.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.mofusya.dice_dice_dice.componet.ModComponents;
import net.mofusya.dice_dice_dice.items.RollItem;
import net.mofusya.ornatelib.lang.SeptiLong;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DiceItem extends Item {

    private static final List<RollItem> rollItems = rollItems();

    public DiceItem(Properties build) {
        super(build);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable Level level, List<Component> component, TooltipFlag flag) {
        super.appendHoverText(itemStack, level, component, flag);
        component.add(Component.translatable("item.dice_dice_dice.dice.desc").withStyle(ChatFormatting.DARK_GRAY));
        component.add(Component.translatable("item.dice_dice_dice.dice.roll_count").withStyle(ChatFormatting.GRAY).append(Component.literal(decodeCount(itemStack).toString()).withStyle(ChatFormatting.DARK_GRAY)));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && hand == InteractionHand.MAIN_HAND) {

            ItemStack itemStack = player.getMainHandItem();

            final int roll = RandomSource.createNewThreadLocalInstance().nextInt(Integer.MAX_VALUE);

            RollItem rollItem = rollItem(roll);
            if (rollItem == null) {
                player.sendSystemMessage(Component.translatable("item.dice_dice_dice.dice.roll", SeptiLong.addComma(String.valueOf(roll)))
                        .append(Component.translatable("item.dice_dice_dice.dice.nice_try")));
            } else if (rollItem.item() == Items.BARRIER) {
                player.addItem(new ItemStack(rollItem.item(), rollItem.count()));
                player.sendSystemMessage(Component.translatable("item.dice_dice_dice.dice.roll", SeptiLong.addComma(String.valueOf(roll)))
                        .append(Component.translatable("item.dice_dice_dice.dice.get_item", SeptiLong.addComma(String.valueOf(2100000)))));
            } else {
                player.addItem(new ItemStack(rollItem.item(), rollItem.count()));
                player.sendSystemMessage(Component.translatable("item.dice_dice_dice.dice.roll", SeptiLong.addComma(String.valueOf(roll)))
                        .append(Component.translatable("item.dice_dice_dice.dice.get_item", (rollItems.indexOf(rollItem) + 1) * 8)));
            }

            player.getCooldowns().addCooldown(this, 15);

            encodeCount(itemStack, decodeCount(itemStack).add());

            return InteractionResultHolder.success(itemStack);
        }

        return super.use(level, player, hand);
    }

    public static RollItem rollItem(final int roll) {

        if (roll < 1000) {
            return new RollItem(Items.BARRIER, 64);
        }

        for (int i = rollItems.size(); i > 0; i--) {
            if (roll < Integer.MAX_VALUE / (i * 8)) {
                return rollItems.get(i - 1);
            }
        }
        return null;
    }

    private static List<RollItem> rollItems() {
        return List.of(
                new RollItem(Items.STONE, 1),
                new RollItem(Items.STONE_BRICKS, 1),
                new RollItem(Items.IRON_NUGGET, 1),
                new RollItem(Items.GOLD_NUGGET, 1),
                new RollItem(Items.IRON_INGOT, 1),
                new RollItem(Items.GOLD_INGOT, 1),
                new RollItem(Items.CAKE, 1),
                new RollItem(Items.IRON_BLOCK, 1),
                new RollItem(Items.GOLD_BLOCK, 1),
                new RollItem(Items.DIAMOND, 1),//80
                new RollItem(Items.DIAMOND_BLOCK, 1),
                new RollItem(Items.EMERALD, 1),
                new RollItem(Items.EMERALD_BLOCK, 1),
                new RollItem(Items.ENDER_PEARL, 1),
                new RollItem(Items.AMETHYST_SHARD, 1),
                new RollItem(Items.ECHO_SHARD, 1),
                new RollItem(Items.BLAZE_ROD, 1),
                new RollItem(Items.ENDER_EYE, 1),
                new RollItem(Items.NAUTILUS_SHELL, 1),
                new RollItem(Items.PRISMARINE_SHARD, 1),
                new RollItem(Items.PRISMARINE_CRYSTALS, 1),//160
                new RollItem(Items.HONEYCOMB, 1),
                new RollItem(Items.SHULKER_SHELL, 1),
                new RollItem(Items.NETHERITE_INGOT, 1),
                new RollItem(Items.NETHERITE_BLOCK, 1),
                new RollItem(Items.DRAGON_BREATH, 1),
                new RollItem(Items.EXPERIENCE_BOTTLE, 1),
                new RollItem(Items.END_CRYSTAL, 1),
                new RollItem(Items.TALL_GRASS, 1),
                new RollItem(Items.GOLDEN_APPLE, 32),
                new RollItem(Items.ENCHANTED_GOLDEN_APPLE, 1),//240
                new RollItem(Items.TOTEM_OF_UNDYING, 1),
                new RollItem(Items.ELYTRA, 1),
                new RollItem(Items.NETHER_STAR, 1),
                new RollItem(Items.BEACON, 1),
                new RollItem(Items.GOLDEN_APPLE, 64),
                new RollItem(Items.ENCHANTED_GOLDEN_APPLE, 8),
                new RollItem(Items.NETHER_STAR, 4),
                new RollItem(Items.BEACON, 4),
                new RollItem(Items.COMMAND_BLOCK, 1),
                new RollItem(Items.CHAIN_COMMAND_BLOCK, 1),//320
                new RollItem(Items.REPEATING_COMMAND_BLOCK, 1),
                new RollItem(Items.STRUCTURE_BLOCK, 1),
                new RollItem(Items.ENCHANTED_GOLDEN_APPLE, 16),
                new RollItem(Items.NETHER_STAR, 16),
                new RollItem(Items.BEACON, 16),
                new RollItem(Items.ENCHANTED_GOLDEN_APPLE, 32),
                new RollItem(Items.BEACON, 32),
                new RollItem(Items.LIGHT, 16),
                new RollItem(Items.BEDROCK, 16),
                new RollItem(Items.NETHER_STAR, 64)//400
        );
    }

    private static void encodeCount(ItemStack itemStack, SeptiLong count) {
        ModComponents.DICE_ROLL_COUNT.set(itemStack, count.getLayer());
    }

    private static SeptiLong decodeCount(ItemStack itemStack) {
        long[] layers = ModComponents.DICE_ROLL_COUNT.get(itemStack);
        if (layers == null || layers.length != SeptiLong.LAYER_SIZE) layers = new long[SeptiLong.LAYER_SIZE];

        return SeptiLong.createFromList(layers);
    }
}
