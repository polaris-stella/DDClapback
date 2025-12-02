package moe.pipo.ddclapback.client.gui;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import moe.pipo.ddclapback.api.DDClapbackApi;
import moe.pipo.ddclapback.client.I18nKey;
import moe.pipo.ddclapback.client.config.DdcModConfig;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public class DdcConfigScreen
{
    public static Screen build(Screen parent)
    {
        DdcModConfig cfg = AutoConfig.getConfigHolder(DdcModConfig.class).get();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(I18nKey.GUI_TITLE.getText());

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        ConfigCategory cat = builder.getOrCreateCategory(Text.empty());

        // Insult Notification toggle
        cat.addEntry(
                entryBuilder
                        .startBooleanToggle(I18nKey.TEXT_OPTION_INSULT_NOTIFICATION.getText(), cfg.insultNotification)
                        .setSaveConsumer(v -> cfg.insultNotification = v)
                        .build()
        );

        // Insult detector selector
        cat.addEntry(
                entryBuilder.startDropdownMenu(
                                I18nKey.TEXT_OPTION_CURRENT_DETECTOR.getText(),
                                cfg.currentDetector,
                                s -> s,
                                Text::literal
                        )
                        .setSelections(getDetectorList())
                        .setSaveConsumer(v -> cfg.currentDetector = v)
                        .build()
        );

        // Insult generator selector
        cat.addEntry(
                entryBuilder.startDropdownMenu(
                                I18nKey.TEXT_OPTION_CURRENT_GENERATOR.getText(),
                                cfg.currentGenerator,
                                s -> s,
                                Text::literal
                        )
                        .setSelections(getGeneratorList())
                        .setSaveConsumer(v -> cfg.currentGenerator = v)
                        .build()
        );

        builder.setSavingRunnable(() -> AutoConfig.getConfigHolder(DdcModConfig.class).save());
        return builder.build();
    }

    private static List<String> getDetectorList()
    {
        return DDClapbackApi.getDetectorNames().stream().toList();
    }

    private static List<String> getGeneratorList()
    {
        return DDClapbackApi.getGeneratorNames().stream().toList();
    }
}
