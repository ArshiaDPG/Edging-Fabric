package org.digitalpear.edging;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;

@Config(name = "edging")
public class EdgingConfig implements ConfigData {

    public boolean modEvenEnabled = true;
}
