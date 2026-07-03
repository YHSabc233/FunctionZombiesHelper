package top.yhsabc233.fzh.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import top.yhsabc233.fzh.config.FzhConfig;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

	@Inject(method = "render(Lnet/minecraft/entity/Entity;DDDFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("HEAD"), cancellable = true)
	private <E extends Entity> void onRender(E entity, double x, double y, double z, float tickProgress, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
		
		// 功能开关（根据定义的字段名调整）
		if (!FzhConfig.CONFIG.playerHiddenStatus) return;
		
		// 只处理玩家实体
		if (!(entity instanceof PlayerEntity otherPlayer)) return;
		
		// 不隐藏自己
		MinecraftClient client = MinecraftClient.getInstance();
		if (otherPlayer == client.player) return;
		
		// 获取本地玩家位置
		if (client.player == null) return;
		Vec3d myPos = client.player.getPos();
		Vec3d otherPos = otherPlayer.getPos();
		
		// 计算平方距离，避免开根号
		double distanceSq = myPos.squaredDistanceTo(otherPos);
		
		// 阈值（平方），例如 1.5 格 → 2.25 平方格
		double thresholdSq = FzhConfig.CONFIG.hideRangeThreshold * FzhConfig.CONFIG.hideRangeThreshold;
		
		if (distanceSq < thresholdSq) {
			ci.cancel(); // 不渲染这个玩家
		}
	}
}