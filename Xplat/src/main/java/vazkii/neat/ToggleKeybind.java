package vazkii.neat;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;

public class ToggleKeybind {

	public static final KeyMapping KEY = new KeyMapping(
			"neat.keybind.toggle", InputConstants.UNKNOWN.getValue(),
			KeyMapping.Category.MISC);

	public static void handle() {
		while (KEY.consumeClick()) {
			NeatConfig.draw = !NeatConfig.draw;
		}
	}

}
