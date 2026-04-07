package net.mofusya.dice_dice_dice.componet.tag;

import net.minecraft.world.item.ItemStack;
import net.mofusya.ornatelib.registries.component.tag.Tags;

public class LongListTag extends Tags {
    public LongListTag(String id) {
        super(id);
    }

    public long[] get(ItemStack itemStack) {
        return itemStack.getOrCreateTag().getLongArray(this.MOD_ID + ":" + this.ID);
    }

    public long get(ItemStack itemStack, int dic) {
        long[] list = this.get(itemStack);
        return list[dic];
    }

    public void set(ItemStack itemStack, long l, int dic) {
        long[] list = this.get(itemStack);
        list[dic] = l;
        itemStack.getOrCreateTag().putLongArray(this.MOD_ID + ":" + this.ID, list);
    }

    public void set(ItemStack itemStack, long[] list) {
        itemStack.getOrCreateTag().putLongArray(this.MOD_ID + ":" + this.ID, list);
    }

    public void set(ItemStack itemStack, int dic) {
        this.set(itemStack, new long[dic]);
    }

    public void add(ItemStack itemStack, long l, int dic) {
        long[] list = this.get(itemStack);
        this.set(itemStack, list[dic] + l, dic);
    }

    public void add(ItemStack itemStack, int dic) {
        this.add(itemStack, 1L, dic);
    }

    public void remove(ItemStack itemStack, long l, int dic) {
        this.add(itemStack, -l, dic);
    }

    public void remove(ItemStack itemStack, int dic) {
        this.remove(itemStack, 1L, dic);
    }

    public void reverse(ItemStack itemStack, int dic) {
        long[] list = this.get(itemStack);
        this.set(itemStack, -list[dic], dic);
    }
}
