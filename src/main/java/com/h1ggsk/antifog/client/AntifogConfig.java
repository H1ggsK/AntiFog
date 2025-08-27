package com.h1ggsk.antifog.client;

import eu.midnightdust.lib.config.MidnightConfig;

public class AntifogConfig extends MidnightConfig {
    public static final String ENTRIES = "entries";
    @Entry(category = ENTRIES) public static boolean dimensionFog = false;
}
