/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.poopmen.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.client.renderer.Sheets;

import net.mcreator.poopmen.mixin.BlockEntityTypeAccessor;
import net.mcreator.poopmen.block.*;
import net.mcreator.poopmen.PoopmenMod;

import java.util.Set;
import java.util.HashSet;
import java.util.Collections;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class PoopmenModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, PoopmenMod.MODID);
	public static final RegistryObject<Block> POOPBLOK;
	public static final RegistryObject<Block> POOPFLORE;
	public static final RegistryObject<Block> POOPWOOD;
	public static final RegistryObject<Block> CANDI;
	public static final RegistryObject<Block> KLENOVISIROP;
	public static final RegistryObject<Block> CANDIWORLD_PORTAL;
	public static final RegistryObject<Block> POOPCANDI;
	public static final RegistryObject<Block> KARAMEL;
	public static final RegistryObject<Block> DFORE;
	public static final RegistryObject<Block> IRISKA;
	public static final RegistryObject<Block> WALL_IRISKA;
	static {
		POOPBLOK = REGISTRY.register("poopblok", PoopblokBlock::new);
		POOPFLORE = REGISTRY.register("poopflore", PoopfloreBlock::new);
		POOPWOOD = REGISTRY.register("poopwood", PoopwoodBlock::new);
		CANDI = REGISTRY.register("candi", CandiBlock::new);
		KLENOVISIROP = REGISTRY.register("klenovisirop", KlenovisiropBlock::new);
		CANDIWORLD_PORTAL = REGISTRY.register("candiworld_portal", CandiworldPortalBlock::new);
		POOPCANDI = REGISTRY.register("poopcandi", PoopcandiBlock::new);
		KARAMEL = REGISTRY.register("karamel", KaramelBlock::new);
		DFORE = REGISTRY.register("dfore", DforeBlock::new);
		IRISKA = REGISTRY.register("iriska", IriskaBlock::new);
		WALL_IRISKA = REGISTRY.register("wall_iriska", WallIriskaBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class BlocksClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			Sheets.addWoodType(PoopmenModWoodTypes.IRISKA_WOOD_TYPE);
		}
	}

	@SubscribeEvent
	public static void registerSigns(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			modify(BlockEntityType.HANGING_SIGN, IRISKA.get(), WALL_IRISKA.get());
		});
	}

	private static void modify(BlockEntityType<?> blockEntityType, Block... blocksToAdd) {
		Set<Block> currentValidBlocks = new HashSet<>(Collections.unmodifiableSet(((BlockEntityTypeAccessor) blockEntityType).getValidBlocks()));
		for (Block block : blocksToAdd)
			currentValidBlocks.add(block);
		((BlockEntityTypeAccessor) blockEntityType).setValidBlocks(currentValidBlocks);
	}
}