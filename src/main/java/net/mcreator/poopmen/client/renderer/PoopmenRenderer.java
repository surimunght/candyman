package net.mcreator.poopmen.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.HumanoidModel;

import net.mcreator.poopmen.entity.PoopmenEntity;

public class PoopmenRenderer extends HumanoidMobRenderer<PoopmenEntity, HumanoidModel<PoopmenEntity>> {
	private final ResourceLocation entityTexture = new ResourceLocation("poopmen:textures/entities/0e6198ae309511f0963400155dfe8a02_cbd249e16d0c11f0963900155dfe8a02.png");

	public PoopmenRenderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<PoopmenEntity>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
		this.addLayer(new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
	}

	@Override
	public ResourceLocation getTextureLocation(PoopmenEntity entity) {
		return entityTexture;
	}
}