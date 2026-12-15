package org.fuseleaf.minecarttrainsfork.config;

import org.fuseleaf.minecarttrainsfork.extension.config.ConfigData;

import org.jspecify.annotations.NonNull;

import me.shedaniel.autoconfig.ConfigHolder;

public class ConfigManager {

    private static ConfigData config;
    private static ConfigHolder<@NonNull ConfigData> holder;

    public static void setConfig(ConfigHolder<@NonNull ConfigData> configHolder) {
        if (configHolder != null) {
            config = configHolder.getConfig();
            holder = configHolder;
        }
    }

    public static ConfigData getConfig() {
        return config;
    }

    public static boolean isConfigAvailable() {
        return config != null;
    }

    public static ConfigHolder<@NonNull ConfigData> getConfigHolder() {
        return holder;
    }

    /* # Get Configuration */

    /* ## General */

    public static boolean shouldBrakingAfterSeparation() {
        return isConfigAvailable() ? config.brakingAfterSeparation : true;
    }

    public static double getCartSpacing() {
        return isConfigAvailable() ? config.cartSpacing / 10.0 : 0.5;
    }
}
