package top.yhsabc233.fzh.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import top.yhsabc233.fzh.Fzh;
import top.yhsabc233.fzh.gui.screen.DebugScreen;

@Mixin(TitleScreen.class)
public class TitleScreenMixin extends Screen {
	protected TitleScreenMixin(Text title) {
		super(title);
	}
	
	@Inject(at = @At("RETURN"), method = "init")
	private void fzhClientInit(CallbackInfo ci) {
		if (Fzh.DEBUG) {
			ButtonWidget debugButton = ButtonWidget.builder(Text.literal("Debug"), button -> {
					var client = MinecraftClient.getInstance();
					client.send(() -> client.setScreen(new DebugScreen(this)));
				})
				.dimensions(0, 0, 40, 20)
				.build();
			addDrawableChild(debugButton);
		}
	}
	
}