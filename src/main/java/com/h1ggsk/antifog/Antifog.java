package com.h1ggsk.antifog;

import com.h1ggsk.antifog.client.AntifogConfig;
import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.api.ModInitializer;

public class Antifog implements ModInitializer {

    @Override
    public void onInitialize() {
        MidnightConfig.init("antifog", AntifogConfig.class);
    }
}
