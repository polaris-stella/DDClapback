package moe.pipo.ddclapback.client.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Util;

import java.util.ArrayList;
import java.util.List;

public class HudNotifier
{
    private static final int COLOR_WHITE = 0xFFFFFFFF;

    private static boolean enabled;
    private static long displayDurationMs = 10000;
    private static final List<Notify> notifies = new ArrayList<>();

    public static void setEnabled(boolean enabled)
    {
        HudNotifier.enabled = enabled;
    }

    public static void setDisplayDurationMs(long displayDurationMs)
    {
        HudNotifier.displayDurationMs = displayDurationMs;
    }

    public static void show(String message)
    {
        long showUntil = Util.getMeasuringTimeMs() + displayDurationMs;
        Notify notify = new Notify(message, showUntil, COLOR_WHITE);
        notifies.add(notify);
    }

    public static void render(DrawContext drawContext, RenderTickCounter renderTickCounter)
    {
        if (!enabled)
        {
            return;
        }

        TextRenderer renderer = MinecraftClient.getInstance().textRenderer;
        long currentTime = Util.getMeasuringTimeMs();
        int windowWidth = drawContext.getScaledWindowWidth();
        int windowHeight = drawContext.getScaledWindowHeight();
        int baseX = windowWidth / 2;
        int baseY = windowHeight / 2 + 50; // Vertical position of the first notification

        Notify notify;
        for (int i = 0; i < notifies.size(); i++)
        {
            notify = notifies.get(i);
            if (notify.showUntil() < currentTime)   // Remove expired notifications
            {
                notifies.remove(i);
                i--;    // Adjust index after removal
                continue;
            }
            int textWidth = renderer.getWidth(notify.message);
            int x = baseX - textWidth / 2;  // Centered horizontally
            int y = baseY + i * (renderer.fontHeight + 1); // Stack vertically with 1 unit spacing
            drawContext.drawTextWithShadow(renderer, notify.message, x, y, notify.color());
        }
    }

    private record Notify(String message, long showUntil, int color)
    {

    }
}
