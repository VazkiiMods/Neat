package vazkii.neat;

import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

import vazkii.neat.mixin.accessors.RenderTypeAccessor;

public class NeatRenderType {
	//https://github.com/UpcraftLP/Orderly/blob/master/src/main/resources/assets/orderly/textures/ui/default_health_bar.png
	public static final Identifier HEALTH_BAR_TEXTURE = Identifier.fromNamespaceAndPath(NeatConfig.MOD_ID, "textures/ui/health_bar_texture.png");

	public static final RenderSetup BAR_SETUP = RenderSetup.builder(NeatRenderPipelines.NEAT_PIPELINE_BASE)
			.withTexture("Sampler0", HEALTH_BAR_TEXTURE)
			.useLightmap()
			.useOverlay()
			.affectsCrumbling()
			.setOitPipelines(NeatRenderPipelines.OIT_NEAT_PIPELINE_SET)
			.createRenderSetup();

	public static final RenderType BAR_RENDER_TYPE = RenderTypeAccessor.create("neat_health_bar", BAR_SETUP);

}
