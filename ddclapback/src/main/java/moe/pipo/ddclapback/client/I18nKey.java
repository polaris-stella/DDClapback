package moe.pipo.ddclapback.client;

import net.minecraft.text.Text;

public enum I18nKey
{
    GUI_TITLE("gui.ddclapback.title"),
    GUI_INSULT_RECEIVED("gui.ddclapback.insultreceived"),
    GUI_INSULT_GENERATED("gui.ddclapback.insultgenerated"),
    GUI_FILL_HINT("gui.ddclapback.fillhint"),
    TEXT_OPTION_INSULT_NOTIFICATION("text.autoconfig.assets.ddclapback.option.trashTalkNotification"),
    TEXT_OPTION_CURRENT_DETECTOR("text.autoconfig.assets.ddclapback.option.currentDetector"),
    TEXT_OPTION_CURRENT_GENERATOR("text.autoconfig.assets.ddclapback.option.currentGenerator");

    private final String key;

    I18nKey(String key)
    {
        this.key = key;
    }

    public String getKey()
    {
        return key;
    }

    public Text getText(Object... args)
    {
        return Text.translatable(getKey(), args);
    }
}
