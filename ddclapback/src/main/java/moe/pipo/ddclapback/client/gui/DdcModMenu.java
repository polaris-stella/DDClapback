package moe.pipo.ddclapback.client.gui;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.autoconfig.AutoConfig;
import moe.pipo.ddclapback.client.config.DdcModConfig;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public class DdcModMenu implements ModMenuApi
{
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory()
    {
        return DdcConfigScreen::build;
    }
}
