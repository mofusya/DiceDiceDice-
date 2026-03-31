package net.mofusya.dice_dice_dice;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.mofusya.dice_dice_dice.items.ModItems;
import net.mofusya.dice_dice_dice.items.ModTabs;

@Mod(DiceDiceDice.MOD_ID)
public class DiceDiceDice {
    public static final String MOD_ID = "dice_dice_dice";

    public DiceDiceDice() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modEventBus);
        ModTabs.TABS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
}
