package net.mofusya.dice_dice_dice.componet;

import net.mofusya.dice_dice_dice.DiceDiceDice;
import net.mofusya.dice_dice_dice.componet.tag.LongListTag;
import net.mofusya.ornatelib.registries.component.TagRegisterer;

public class ModComponents {
    public static final TagRegisterer TAGS = new TagRegisterer(DiceDiceDice.MOD_ID);

    public static final LongListTag DICE_ROLL_COUNT = TAGS.register(new LongListTag("dice_roll_count"));
}
