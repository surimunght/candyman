/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.poopmen.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fluids.FluidType;

import net.mcreator.poopmen.fluid.types.KlenovisiropFluidType;
import net.mcreator.poopmen.PoopmenMod;

public class PoopmenModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, PoopmenMod.MODID);
	public static final RegistryObject<FluidType> KLENOVISIROP_TYPE = REGISTRY.register("klenovisirop", KlenovisiropFluidType::new);
}