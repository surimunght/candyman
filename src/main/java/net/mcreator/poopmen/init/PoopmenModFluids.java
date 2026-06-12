/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.poopmen.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.poopmen.fluid.KlenovisiropFluid;
import net.mcreator.poopmen.PoopmenMod;

public class PoopmenModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(ForgeRegistries.FLUIDS, PoopmenMod.MODID);
	public static final RegistryObject<FlowingFluid> KLENOVISIROP = REGISTRY.register("klenovisirop", KlenovisiropFluid.Source::new);
	public static final RegistryObject<FlowingFluid> FLOWING_KLENOVISIROP = REGISTRY.register("flowing_klenovisirop", KlenovisiropFluid.Flowing::new);

	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(KLENOVISIROP.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_KLENOVISIROP.get(), RenderType.translucent());
		}
	}
}