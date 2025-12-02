package moe.pipo.ddclapback.client.config;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;

@Config(name = "assets.ddclapback")
public class DdcModConfig implements ConfigData
{
    public boolean insultNotification = true; // Notify when insult is received
    public String currentDetector = ""; // Current insult detector
    public String currentGenerator = ""; // Current insult generator
}
