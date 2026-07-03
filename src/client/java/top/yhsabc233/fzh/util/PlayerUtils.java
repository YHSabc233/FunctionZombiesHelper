package top.yhsabc233.fzh.util;

import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

/// 一些用于客户端玩家的工具。<br>
/// Some useful tools to client player.
@SuppressWarnings("unused")
public class PlayerUtils {
	public static final Text FEEDBACK_PREFIX = Text.of("§r§f[§c§lFZH§r§f] ");

	/// 向聊天栏发送一条带有音效仅客户端可见反馈信息。<br>
	/// Send a chat feedback to client player with sound.
	public static void sendSimpleChatFeedback(MinecraftClient client, Text text, FEEDBACK_TYPE type) {
		ClientPlayerEntity player = client.player;
		if (player == null) return;
		
		Text message = FEEDBACK_PREFIX.copy().append(text);
		
		if (type != FEEDBACK_TYPE.NONE) {
			if (type == FEEDBACK_TYPE.SUCCESS)
				player.playSound(
					SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(),
					1f,
					2f
				);
			else if (type == FEEDBACK_TYPE.FAILED)
				player.playSound(
					SoundEvents.BLOCK_NOTE_BLOCK_BASS.value(),
					1f,
					1f
				);
		}
		
		player.sendMessage(message, false);
	}

	/// 使用 `CommandContext<FabricClientCommandSource>`向客户端发送聊天反馈 <br>
	/// Use `CommandContext<FabricClientCommandSource>` send command feedback to client player.
	public static void sendChatCommandFeedback(CommandContext<FabricClientCommandSource> context, Text text, FEEDBACK_TYPE type) {
		Text message = FEEDBACK_PREFIX.copy().append(text);
		ClientPlayerEntity player = MinecraftClient.getInstance().player;
		if (player == null) return;
		
		if (type != FEEDBACK_TYPE.NONE) {
			if (type == FEEDBACK_TYPE.SUCCESS)
				player.playSound(
					SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(),
					1f,
					2f
				);
			else if (type == FEEDBACK_TYPE.FAILED)
				player.playSound(
					SoundEvents.BLOCK_NOTE_BLOCK_BASS.value(),
					1f,
					1f
				);
		}
		
		context.getSource().sendFeedback(message);
	}

	public static void sendSimpleMuteChatFeedback(MinecraftClient client, Text text) { sendSimpleChatFeedback(client, text, FEEDBACK_TYPE.NONE); }

	public static void sendMuteChatFeedback(CommandContext<FabricClientCommandSource> context, Text text) { sendChatCommandFeedback(context, text, FEEDBACK_TYPE.NONE); }

	/// 发送信息 `未知的命令，请输入/fzh help获取帮助。` <br>
	/// Send a message "Unknown command, please type `/fzh help` to get help."
	public static void sendUnknownChatFeedback(CommandContext<FabricClientCommandSource> context) { sendMuteChatFeedback(context, Text.translatable("fzh.message.unknown")); }
	
}
