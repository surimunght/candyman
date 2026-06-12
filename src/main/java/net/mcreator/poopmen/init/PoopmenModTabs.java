/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.poopmen.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.poopmen.PoopmenMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class PoopmenModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PoopmenMod.MODID);
	public static final RegistryObject<CreativeModeTab> POOP = REGISTRY.register("poop",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.poopmen.poop")).icon(() -> new ItemStack(PoopmenModBlocks.POOPBLOK.get())).displayItems((parameters, tabData) -> {
				tabData.accept(PoopmenModBlocks.POOPBLOK.get().asItem());
				tabData.accept(PoopmenModBlocks.POOPFLORE.get().asItem());
				tabData.accept(PoopmenModBlocks.POOPWOOD.get().asItem());
				tabData.accept(PoopmenModItems.POOPPIXAR.get());
				tabData.accept(PoopmenModBlocks.POOPCANDI.get().asItem());
			}).build());
	public static final RegistryObject<CreativeModeTab> CANDISMIMI = REGISTRY.register("candismimi",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.poopmen.candismimi")).icon(() -> new ItemStack(Blocks.CAKE)).displayItems((parameters, tabData) -> {
				tabData.accept(PoopmenModBlocks.CANDI.get().asItem());
				tabData.accept(PoopmenModItems.KLENOVISIROP_BUCKET.get());
				tabData.accept(PoopmenModItems.CANDIWORLD.get());
				tabData.accept(PoopmenModBlocks.POOPCANDI.get().asItem());
				tabData.accept(PoopmenModItems.CANDIDOLOR.get());
				tabData.accept(PoopmenModBlocks.DFORE.get().asItem());
				tabData.accept(PoopmenModBlocks.IRISKA.get().asItem());
			}).withTabsBefore(POOP.getId()).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(PoopmenModBlocks.POOPFLORE.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(PoopmenModItems.POOPMEN_SPAWN_EGG.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(PoopmenModItems.POOPPIXAR.get());
			tabData.accept(PoopmenModItems.CANDIWORLD.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(PoopmenModItems.CANDIDOLOR.get());
		}
	}
}