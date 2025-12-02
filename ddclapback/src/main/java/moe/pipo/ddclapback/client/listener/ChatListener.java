package moe.pipo.ddclapback.client.listener;

import com.mojang.authlib.GameProfile;
import moe.pipo.ddclapback.client.DetectorManager;
import moe.pipo.ddclapback.client.I18nKey;
import moe.pipo.ddclapback.client.RetortManager;
import moe.pipo.ddclapback.client.gui.HudNotifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.text.Text;

import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;


public class ChatListener
{
    private ChatListener()
    {
    }

    public static boolean onChatReceived(Text text, @org.jetbrains.annotations.Nullable SignedMessage message, @org.jetbrains.annotations.Nullable GameProfile profile, MessageType.Parameters parameters, Instant instant)
    {
        CompletableFuture.runAsync(() ->
                {
                    if (message == null)
                    {
                        return;
                    }

                    // Avoid scolding yourself
                    String ownName = MinecraftClient.getInstance().getGameProfile().getName();
                    String senderName = profile != null ? profile.getName() : null;
                    if (senderName != null && Objects.equals(ownName, senderName))
                    {
                        return;
                    }

                    String messageString = message.getContent().getString();
                    if (!DetectorManager.isInsult(messageString))
                    {
                        return;
                    }
                    HudNotifier.show(I18nKey.GUI_INSULT_RECEIVED.getText(senderName, messageString).getString());

                    String retort = RetortManager.generateRetort(senderName, messageString);
                    HudNotifier.show(I18nKey.GUI_INSULT_GENERATED.getText(retort).getString());
                    HudNotifier.show(I18nKey.GUI_FILL_HINT.getText(RetortManager.getKeyBinding().getBoundKeyLocalizedText()).getString());
                }
        );
        return true; // Allow this message continue showing.
    }
}
