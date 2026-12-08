package vazkii.neat;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.*;

import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.oit.OitPipelineSet;

import vazkii.neat.mixin.accessors.RenderPipelinesAccessor;

public class NeatRenderPipelines {

	public static final RenderPipeline NEAT_PIPELINE_BASE = RenderPipelinesAccessor.register(
			RenderPipeline.builder(RenderPipelinesAccessor.getEntityEmissiveSnippet())
					.withLocation("pipeline/entity_translucent_emissive_additive")
					.withShaderDefine("ALPHA_CUTOUT", 0.01F)
					.withShaderDefine("PER_FACE_LIGHTING")
					.withBindGroupLayout(BindGroupLayouts.SAMPLER1)
					.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA))
					.withCull(false)
					.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
					.build()
	);

	public static final RenderPipeline.Snippet OIT_NEAT_SNIPPET = RenderPipeline.builder()
			.withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
			.withBindGroupLayout(BindGroupLayouts.FOG)
			.withBindGroupLayout(BindGroupLayouts.LIGHTING)
			.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
			.withVertexShader("core/entity")
			.withFragmentShader("core/entity")
			.withVertexBinding(0, DefaultVertexFormat.ENTITY)
			.withPrimitiveTopology(PrimitiveTopology.QUADS)
			.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
			//The below is needed to make the health bar brighter, but we can't use that yet, cuz OIT seems to apply its own color target and they don't match rn
			//todo .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA))
			.withShaderDefine("ALPHA_CUTOUT", 0.01F)
			.buildSnippet();

	public static final OitPipelineSet OIT_NEAT_PIPELINE_SET = RenderPipelinesAccessor.register(
			OitPipelineSet.builder("neat_entity_emissive", RenderPipeline.builder(OIT_NEAT_SNIPPET).withCull(false))
					.withAccumulateModifier(
							accumulate -> accumulate
									.withShaderDefine("PER_FACE_LIGHTING")
									.withShaderDefine("EMISSIVE")
									.withBindGroupLayout(BindGroupLayouts.SAMPLER1)
					)
					.build()
	);

}
