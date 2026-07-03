package top.yhsabc233.fzh.function;

import net.minecraft.client.MinecraftClient;
import top.yhsabc233.fzh.config.FzhConfig;

/**
 * 血量显示功能的核心控制类。
 * 负责判断 HUD 是否应该渲染，不负责实际绘制。
 */
public class HealthDisplay {
    private static final MinecraftClient client = MinecraftClient.getInstance();
    private static final FzhConfig CONFIG = FzhConfig.CONFIG;

    /**
     * 判断血量 HUD 是否应当在当前帧渲染。
     * 只有所有条件全部满足时才返回 true，缺一不可。
     *
     * @return true 表示应该绘制 HUD，false 表示应该隐藏
     */
    public static boolean shouldRender() {
        return notInPositionModifyMode()     // 不在拖动位置模式
                && hudIsVisible()           // HUD 未被 F1 强制隐藏，或已开启“始终显示”
                && debugScreenIsHidden()    // 未按 F3 打开调试屏幕，或已开启“始终显示”
                && featuresAreEnabled();    // 功能开关和全局开关都已启用
    }

    /**
     * 排除“位置修改模式”：当玩家正在拖拽调整 HUD 位置时，不渲染，
     * 防止拖拽过程中画面闪烁或位置错乱。
     */
    private static boolean notInPositionModifyMode() {
        return !FzhConfig.positionModifying;
    }

    /**
     * 检查 HUD 可见性：
     * 如果游戏自带的 HUD 隐藏开关（F1）未开启，则正常显示；
     * 如果已开启，但模组配置中勾选了“始终显示”（alwaysDisplayed），则忽略 F1 强制显示。
     */
    private static boolean hudIsVisible() {
        return !client.options.hudHidden || CONFIG.alwaysDisplayed;
    }

    /**
     * 检查调试屏幕状态：
     * F3 调试屏幕开启时画面信息已足够密集，此时隐藏血量 HUD 避免遮挡。
     * 但如果 alwaysDisplayed 为 true，则忽略 F3 状态，强制显示。
     */
    private static boolean debugScreenIsHidden() {
        return !client.getDebugHud().shouldShowDebugHud() || CONFIG.alwaysDisplayed;
    }

    /**
     * 检查总功能开关：
     * 血量显示独立开关（hpdpSwitch）和模组全局开关（globalSwitch）必须同时为 true。
     */
    private static boolean featuresAreEnabled() {
        return CONFIG.hpdpSwitch && CONFIG.globalSwitch;
    }
}