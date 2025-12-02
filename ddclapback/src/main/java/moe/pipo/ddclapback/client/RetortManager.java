package moe.pipo.ddclapback.client;

import com.llamalad7.mixinextras.utils.CompatibilityHelper;
import moe.pipo.ddclapback.DDClapback;
import moe.pipo.ddclapback.api.InsultGenerator;
import moe.pipo.ddclapback.client.gui.HudNotifier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class RetortManager
{
    private static final KeyBinding keyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.ddclapback.fill_retort",
            InputUtil.Type.KEYSYM,
            InputUtil.GLFW_KEY_PAGE_DOWN,
            DDClapback.MOD_ID + ".fill_retort")
    );

    private static String latestRetort = null;
    private static InsultGenerator currentGenerator = null;

    private RetortManager()
    {
    }

    public static void registerKeyBindings()
    {
        ClientTickEvents.END_CLIENT_TICK.register(client ->
        {
            while (keyBinding.wasPressed())
            {
                RetortManager.fillRetorts();
            }
        });
    }

    public static KeyBinding getKeyBinding()
    {
        return keyBinding;
    }

    public static String generateRetort(String senderName, String insult)
    {
        String retort = currentGenerator.generate(senderName, insult);
        setLatestRetort(retort);
        return retort;
    }

    public static void setCurrentGenerator(InsultGenerator currentGenerator)
    {
        RetortManager.currentGenerator = currentGenerator;
    }

    public static void setLatestRetort(String latestRetort)
    {
        RetortManager.latestRetort = latestRetort;
    }

    public static void fillRetorts()
    {
        if (latestRetort == null)
        {
            CompletableFuture.runAsync(() ->
            {
                String retort = currentGenerator.generate("", "");
                setLatestRetort(retort);
                fillRetorts();
            });
        }
        MinecraftClient client = MinecraftClient.getInstance();
        client.setScreen(new ChatScreen(latestRetort));
        setLatestRetort(null);
    }

}
