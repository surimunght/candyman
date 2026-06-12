/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.poopmen.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.ForgeSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.BlockItem;

import net.mcreator.poopmen.item.*;
import net.mcreator.poopmen.PoopmenMod;

public class PoopmenModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, PoopmenMod.MODID);
	public static final RegistryObject<Item> POOPBLOK;
	public static final RegistryObject<Item> POOPFLORE;
	public static final RegistryObject<Item> POOPWOOD;
	public static final RegistryObject<Item> POOPMEN_SPAWN_EGG;
	public static final RegistryObject<Item> POOPPIXAR;
	public static final RegistryObject<Item> OBERTKA;
	public static final RegistryObject<Item> CANDIS;
	public static final RegistryObject<Item> CANDI;
	public static final RegistryObject<Item> KLENOVISIROP_BUCKET;
	public static final RegistryObject<Item> CANDIWORLD;
	public static final RegistryObject<Item> POOPCANDI;
	public static final RegistryObject<Item> CANDIDOLOR;
	public static final RegistryObject<Item> KARAMEL;
	public static final RegistryObject<Item> DFORE;
	public static final RegistryObject<Item> IRISKA;
	static {
		POOPBLOK = block(PoopmenModBlocks.POOPBLOK);
		POOPFLORE = block(PoopmenModBlocks.POOPFLORE);
		POOPWOOD = block(PoopmenModBlocks.POOPWOOD);
		POOPMEN_SPAWN_EGG = REGISTRY.register("poopmen_spawn_egg", () -> new ForgeSpawnEggItem(PoopmenModEntities.POOPMEN, -10079488, -10092544, new Item.Properties()));
		POOPPIXAR = REGISTRY.register("pooppixar", PooppixarItem::new);
		OBERTKA = REGISTRY.register("obertka", ObertkaItem::new);
		CANDIS = REGISTRY.register("candis", CandisItem::new);
		CANDI = block(PoopmenModBlocks.CANDI);
		KLENOVISIROP_BUCKET = REGISTRY.register("klenovisirop_bucket", KlenovisiropItem::new);
		CANDIWORLD = REGISTRY.register("candiworld", CandiworldItem::new);
		POOPCANDI = block(PoopmenModBlocks.POOPCANDI);
		CANDIDOLOR = REGISTRY.register("candidolor", CandidolorItem::new);
		KARAMEL = block(PoopmenModBlocks.KARAMEL);
		DFORE = block(PoopmenModBlocks.DFORE);
		IRISKA = hangingSignBlock(PoopmenModBlocks.IRISKA, PoopmenModBlocks.WALL_IRISKA, new Item.Properties().stacksTo(16));
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return block(block, new Item.Properties());
	}

	private static RegistryObject<Item> block(RegistryObject<Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}

	private static RegistryObject<Item> hangingSignBlock(RegistryObject<Block> block, RegistryObject<Block> wallBlock) {
		return hangingSignBlock(block, wallBlock, new Item.Properties());
	}

	private static RegistryObject<Item> hangingSignBlock(RegistryObject<Block> block, RegistryObject<Block> wallBlock, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new HangingSignItem(block.get(), wallBlock.get(), properties));
	}
}