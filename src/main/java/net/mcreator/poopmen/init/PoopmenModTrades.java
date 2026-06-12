/*
*	MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.poopmen.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.common.BasicItemListing;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class PoopmenModTrades {
	@SubscribeEvent
	public static void registerTrades(VillagerTradesEvent event) {
		if (event.getType() == PoopmenModVillagerProfessions.POOPMENSHOP.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(PoopmenModItems.CANDIDOLOR.get(), 15), new ItemStack(PoopmenModItems.CANDIWORLD.get()), 10, 5, 0.05f));
		}
		if (event.getType() == PoopmenModVillagerProfessions.POOPMENSHOP.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(PoopmenModItems.CANDIDOLOR.get(), 5), new ItemStack(PoopmenModItems.POOPPIXAR.get()), 10, 5, 0.05f));
		}
		if (event.getType() == PoopmenModVillagerProfessions.POOPMENSHOP.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(PoopmenModItems.CANDIDOLOR.get(), 15), new ItemStack(Items.DIAMOND, 3), 10, 5, 0.05f));
		}
	}
}