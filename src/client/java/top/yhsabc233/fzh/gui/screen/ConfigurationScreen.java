package top.yhsabc233.fzh.gui.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ConfigurationScreen extends Screen {
	private final Screen parent;
	
	protected ConfigurationScreen(Screen parent) {
		super(Text.empty());
		this.parent = parent;
	}
	
	@Override
	protected void init() {
		super.init();
	}
	
	@Override
	public void close() {
		if (client != null) client.setScreen(parent);
	}
	
}
