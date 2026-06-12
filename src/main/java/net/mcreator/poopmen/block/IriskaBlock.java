package net.mcreator.poopmen.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.CeilingHangingSignBlock;

import net.mcreator.poopmen.init.PoopmenModWoodTypes;

public class IriskaBlock extends CeilingHangingSignBlock {
	public IriskaBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1f, 10f).noCollission().isRedstoneConductor((bs, br, bp) -> false).forceSolidOn(), PoopmenModWoodTypes.IRISKA_WOOD_TYPE);
	}
}