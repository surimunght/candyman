package net.mcreator.poopmen.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class CandidolorItem extends Item {
	public CandidolorItem() {
		super(new Item.Properties().rarity(Rarity.UNCOMMON));
	}

	@Override
	public boolean isPiglinCurrency(ItemStack stack) {
		return true;
	}
}