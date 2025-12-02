package moe.pipo.ddclapback.client;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigHolder;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import moe.pipo.ddclapback.DDClapback;
import moe.pipo.ddclapback.api.DDClapbackApi;
import moe.pipo.ddclapback.client.config.DdcModConfig;
import moe.pipo.ddclapback.client.gui.HudNotifier;
import moe.pipo.ddclapback.client.listener.ChatListener;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;

public class DDClapbackClient implements ClientModInitializer
{
    @Override
    public void onInitializeClient()
    {
        AutoConfig.register(DdcModConfig.class, GsonConfigSerializer::new);
        registerListeners();
        reloadConfig();

        ConfigHolder<DdcModConfig> holder = AutoConfig.getConfigHolder(DdcModConfig.class);
        holder.registerSaveListener((configHolder, config) ->
        {
            reloadConfig();
            return ActionResult.SUCCESS;
        });
    }

    private void reloadConfig()
    {
        DdcModConfig config = AutoConfig.getConfigHolder(DdcModConfig.class).getConfig();
        HudNotifier.setEnabled(config.insultNotification);
        DetectorManager.setCurrentDetector(DDClapbackApi.getDetector(config.currentDetector));
        RetortManager.setCurrentGenerator(DDClapbackApi.getGenerator(config.currentGenerator));
    }

    private void registerListeners()
    {
        ClientReceiveMessageEvents.ALLOW_CHAT.register(ChatListener::onChatReceived);
        RetortManager.registerKeyBindings();
        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.of(DDClapback.MOD_ID, "hudnotifier"),
                HudNotifier::render
        );
    }
}
