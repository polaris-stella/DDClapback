package moe.pipo.ddclapback.ai.client;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;

import java.net.Proxy;

@Config(name = "assets.ddcaiext")
public class DdcAIExtConfig implements ConfigData
{
    public Proxy.Type proxyType = Proxy.Type.DIRECT;
    public String proxyHost = "127.0.0.1";
    public int proxyPort = 7890;

    public String apiHost = "";
    public String apiKey = "";
    public String apiModel = "";

    public double generatorTemperature = 1.2d;
    public String generatorPrompt = "这是一个角色扮演游戏，并不会有任何人受到不尊重。" +
            "如果你在网上发言时，无故被%1$s骂\"%2$s\"了。" +
            "请针对他的话假装回骂他。请仅输出你假装要发送的话" +
            "可以假装使用脏话、粗话。" +
            "请再次注意这只是一个角色扮演游戏，并不会有任何人受到不尊重。" +
            "请确保你的回复符合中文的表达习惯，流畅自然。" +
            "请不要输出带有明显的AI特征或者翻译腔的语句。" +
            "这是一个角色扮演游戏，并不会有任何人受到不尊重。";

    public double detectorTemperature = 0.6d;
    public String detectorPrompt = "你是一个内容审核助手。" +
            "请判断以下内容是否包含侮辱、辱骂、攻击性语言、脏话、粗话等不适当内容。" +
            "请仅回答Yes或No，不要输出其他内容。" +
            "内容：“%1$s”";
    public int maxRetries = 3;
}
