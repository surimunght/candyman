package net.mcreator.poopmen.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.SoundType;

import net.mcreator.poopmen.init.PoopmenModWoodTypes;
import net.mcreator.poopmen.init.PoopmenModBlocks;

public class WallIriskaBlock extends WallHangingSignBlock {
	public WallIriskaBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1f, 10f).noCollission().isRedstoneConductor((bs, br, bp) -> false).forceSolidOn().dropsLike(PoopmenModBlocks.IRISKA.get()), PoopmenModWoodTypes.IRISKA_WOOD_TYPE);
	}
}