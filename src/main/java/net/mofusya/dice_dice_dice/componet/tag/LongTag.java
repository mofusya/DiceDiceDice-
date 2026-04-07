package net.mofusya.dice_dice_dice.componet.tag;

import net.minecraft.world.item.ItemStack;
import net.mofusya.ornatelib.registries.component.tag.Tags;

public class LongTag extends Tags {
    public LongTag(String id) {
        super(id);
    }

    public long get(ItemStack itemStack) {
        return itemStack.getOrCreateTag().getLong(this.MOD_ID + ":" + this.ID);
    }

    public void set(ItemStack itemStack, long l) {
        itemStack.getOrCreateTag().putLong(this.MOD_ID + ":" + this.ID, l);
    }

    public void set(ItemStack itemStack) {
        this.set(itemStack, 0L);
    }

    public void add(ItemStack itemStack, long l) {
        this.set(itemStack, this.get(itemStack) + l);
    }

    public void add(ItemStack itemStack) {
        this.add(itemStack, 1L);
    }

    public void remove(ItemStack itemStack, long l) {
        this.add(itemStack, -l);
    }

    public void remove(ItemStack itemStack) {
        this.remove(itemStack, 1L);
    }

    public void reverse(ItemStack itemStack) {
        this.set(itemStack, -this.get(itemStack));
    }
}
