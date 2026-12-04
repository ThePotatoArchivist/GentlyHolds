package archives.tater.gentlyholds.client;

import archives.tater.gentlyholds.GentlyHolds;

import net.fabricmc.api.ClientModInitializer;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

public class GentlyHoldsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, GentlyHolds.id("entity"), EntityItemModelRenderer.Unbaked.CODEC);
	}
}
