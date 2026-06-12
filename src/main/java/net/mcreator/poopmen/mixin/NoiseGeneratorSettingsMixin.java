package net.mcreator.poopmen.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.Holder;

import net.mcreator.poopmen.init.PoopmenModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements PoopmenModBiomes.PoopmenModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> poopmen_dimensionTypeReference;

	@WrapMethod(method = "surfaceRule")
	public SurfaceRules.RuleSource surfaceRule(Operation<SurfaceRules.RuleSource> original) {
		SurfaceRules.RuleSource retval = original.call();
		if (this.poopmen_dimensionTypeReference != null) {
			retval = PoopmenModBiomes.adaptSurfaceRule(retval, this.poopmen_dimensionTypeReference);
		}
		return retval;
	}

	@Override
	public void setpoopmenDimensionTypeReference(Holder<DimensionType> dimensionType) {
		this.poopmen_dimensionTypeReference = dimensionType;
	}
}