package moe.pipo.ddclapback.ai.client;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import moe.pipo.ddclapback.api.DDClapbackApi;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.util.ActionResult;

import java.net.InetSocketAddress;
import java.net.Proxy;

public class DdcAIExtClient implements ClientModInitializer
{
    private AIInsultGenerator generator;
    private AIInsultDetector detector;

    public void reloadConfig()
    {
        DdcAIExtConfig config = AutoConfig.getConfigHolder(DdcAIExtConfig.class).getConfig();

        OpenAIClient aiClient = new OpenAIClient();
        aiClient.setApiHost(config.apiHost);
        aiClient.setApiKey(config.apiKey);
        aiClient.setModel(config.apiModel);
        aiClient.setMaxRetries(config.maxRetries);
        Proxy proxy = config.proxyType == Proxy.Type.DIRECT ? Proxy.NO_PROXY : new Proxy(config.proxyType, new InetSocketAddress(config.proxyHost, config.proxyPort));
        aiClient.setProxy(proxy);

        generator.setPrompt(config.generatorPrompt);
        generator.setTemperature(config.generatorTemperature);
        generator.setAIClient(aiClient);

        detector.setPrompt(config.detectorPrompt);
        detector.setTemperature(config.detectorTemperature);
        detector.setAIClient(aiClient);
    }

    @Override
    public void onInitializeClient()
    {
        AutoConfig.register(DdcAIExtConfig.class, GsonConfigSerializer::new);
        AutoConfig.getConfigHolder(DdcAIExtConfig.class).registerSaveListener((configHolder, config) ->
        {
            reloadConfig();
            return ActionResult.SUCCESS;
        });
        generator = DDClapbackApi.getGenerator(AIInsultGenerator.class);
        detector = DDClapbackApi.getDetector(AIInsultDetector.class);
        reloadConfig();
    }
}