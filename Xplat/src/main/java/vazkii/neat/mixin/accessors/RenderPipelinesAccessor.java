package vazkii.neat.mixin.accessors;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RenderPipelines.class)
public interface RenderPipelinesAccessor {

	@Accessor("ENTITY_EMISSIVE_SNIPPET")
	static RenderPipeline.Snippet getEntityEmissiveSnippet() {
		throw new AssertionError("Untransformed @Accessor");
	}

	@Invoker("register")
	static RenderPipeline register(RenderPipeline pipeline) {
		throw new AssertionError("Untransformed @Accessor");
	}

	@Invoker("register")
	static OitPipelineSet register(OitPipelineSet oitPipelineSet) {
		throw new AssertionError("Untransformed @Accessor");
	}
}
