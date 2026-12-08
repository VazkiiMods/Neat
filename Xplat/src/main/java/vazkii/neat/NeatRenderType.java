package vazkii.neat;

import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

import vazkii.neat.mixin.accessors.RenderTypeAccessor;

public class NeatRenderType {
	//https://github.com/UpcraftLP/Orderly/blob/master/src/main/resources/assets/orderly/textures/ui/default_health_bar.png
	public static final Identifier HEALTH_BAR_TEXTURE = Identifier.fromNamespaceAndPath(NeatConfig.MOD_ID, "textures/ui/health_bar_texture.png");

	public static final RenderSetup BAR_SETUP = RenderSetup.builder(
			oitStage -> RenderPipelines.entity(new RenderPipelines.EntityParameters(EntityRenderPipelineVariant.TRANSLUCENT_EMISSIVE, oitStage)))
			.withTexture("Sampler0", HEALTH_BAR_TEXTURE)
			.useLightmap()
			.useOverlay()
			.affectsCrumbling()
			.createRenderSetup();

	public static final RenderType BAR_RENDER_TYPE = RenderTypeAccessor.create("neat_health_bar", BAR_SETUP);

}
