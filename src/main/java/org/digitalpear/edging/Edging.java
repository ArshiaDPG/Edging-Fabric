package org.digitalpear.edging;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ModInitializer;

public class Edging implements ModInitializer {

    @Override
    public void onInitialize() {
        AutoConfig.register(EdgingConfig.class, GsonConfigSerializer::new);
    }
}
