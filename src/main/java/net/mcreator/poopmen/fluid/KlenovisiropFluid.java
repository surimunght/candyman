package net.mcreator.poopmen.fluid;

import net.minecraftforge.fluids.ForgeFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.poopmen.init.PoopmenModItems;
import net.mcreator.poopmen.init.PoopmenModFluids;
import net.mcreator.poopmen.init.PoopmenModFluidTypes;
import net.mcreator.poopmen.init.PoopmenModBlocks;

public abstract class KlenovisiropFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> PoopmenModFluidTypes.KLENOVISIROP_TYPE.get(), () -> PoopmenModFluids.KLENOVISIROP.get(), () -> PoopmenModFluids.FLOWING_KLENOVISIROP.get())
			.explosionResistance(100f).bucket(() -> PoopmenModItems.KLENOVISIROP_BUCKET.get()).block(() -> (LiquidBlock) PoopmenModBlocks.KLENOVISIROP.get());

	private KlenovisiropFluid() {
		super(PROPERTIES);
	}

	public static class Source extends KlenovisiropFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends KlenovisiropFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}