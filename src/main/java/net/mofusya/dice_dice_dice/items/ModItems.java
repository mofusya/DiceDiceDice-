package net.mofusya.dice_dice_dice.items;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.dice_dice_dice.DiceDiceDice;
import net.mofusya.dice_dice_dice.items.item.DiceItem;
import net.mofusya.ornatelib.registries.OrnateItemDeferredRegister;

public class ModItems {
    public static final OrnateItemDeferredRegister ITEMS = OrnateItemDeferredRegister.create(DiceDiceDice.MOD_ID);

    public static final RegistryObject<Item> DICE = ITEMS.register("dice", DiceItem::new, new Item.Properties().stacksTo(1));
}
