package net.mofusya.dice_dice_dice.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.dice_dice_dice.DiceDiceDice;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DiceDiceDice.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register(DiceDiceDice.MOD_ID, () -> CreativeModeTab.builder()
            .title(Component.translatable("tab." + DiceDiceDice.MOD_ID + ".main"))
            .icon(() -> new ItemStack(ModItems.DICE.get()))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.DICE.get());
            })
            .build());
}
