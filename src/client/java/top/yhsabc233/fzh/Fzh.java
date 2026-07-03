package top.yhsabc233.fzh;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.yhsabc233.fzh.command.FzhCommand;
import top.yhsabc233.fzh.config.FzhConfig;
import top.yhsabc233.fzh.config.FzhConfigManager;
import top.yhsabc233.fzh.config.FzhKeyBinding;
import top.yhsabc233.fzh.gui.hud.HealthDisplayHud;
import top.yhsabc233.fzh.util.FEEDBACK_TYPE;
import top.yhsabc233.fzh.util.PlayerUtils;

import java.util.Locale;

public class Fzh implements ClientModInitializer {
    public static final String MOD_ID = "yhs_fzh";
    public static final Logger LOGGER = LoggerFactory.getLogger("FZH");

    /// 调试功能开关，如果为`true`可启用部分特殊功能。
    public static final boolean DEBUG = false;

    @Override
    public void onInitializeClient() {
        // Backend
        FzhKeyBinding.register();
        FzhCommand.register();
        FzhConfig.init();

        // Visual
        HealthDisplayHud.register();

        // 提示模组是否处于测试版本
        ClientPlayConnectionEvents.JOIN.register((clientPlayNetworkHandler, packetSender, minecraftClient) -> {
            if (FzhConfig.CONFIG.betaTipEnabled) {
                SystemToast.add(
                        minecraftClient.getToastManager(),
                        SystemToast.Type.NARRATOR_TOGGLE,
                        Text.translatable("fzh.tips.usingbetaversion.title"),
                        Text.translatable("fzh.tips.usingbetaversion.description")
                );
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (FzhKeyBinding.playerHiddenKey.wasPressed()) {
                FzhConfig.CONFIG.playerHiddenStatus = !FzhConfig.CONFIG.playerHiddenStatus;
                FzhConfigManager.saveConfig();

                if (client.player != null) {
                    if (FzhConfig.CONFIG.playerHiddenSound) {
                        PlayerUtils.sendSimpleChatFeedback(
                                client,
                                Text.literal("玩家隐藏已" + (FzhConfig.CONFIG.playerHiddenStatus ? "§a开启" : "§c关闭")), ((FzhConfig.CONFIG.playerHiddenStatus ? FEEDBACK_TYPE.SUCCESS : FEEDBACK_TYPE.FAILED))
                        );
                    } else {
                        PlayerUtils.sendSimpleMuteChatFeedback(
                                client,
                                Text.literal("玩家隐藏已" + (FzhConfig.CONFIG.playerHiddenStatus ? "§a开启" : "§c关闭"))
                        );
                    }
                }

            }
        });

        String langTag = Locale.getDefault().toLanguageTag().toLowerCase();
        if (langTag.equals("zh-cn")) {
            LOGGER.info("[FZH] Function Zombies Helper 模组加载成功。");
        } else if (langTag.startsWith("zh")) {
            LOGGER.info("[FZH] Function Zombies Helper 模組載入完成。");
        } else {
            LOGGER.info("[FZH] Function Zombies Helper loaded successfully.");
        }

    }

}
