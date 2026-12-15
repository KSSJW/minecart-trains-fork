package org.fuseleaf.minecarttrainsfork.client.extension.config;

import org.fuseleaf.minecarttrainsfork.config.ConfigManager;
import org.fuseleaf.minecarttrainsfork.extension.config.ConfigData;
import org.fuseleaf.minecarttrainsfork.util.Constant;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;

import net.minecraft.network.chat.Component;

public class ConfigGuiBuilder {

    public static ConfigBuilder getServer() {
        ConfigData config = ConfigManager.getConfig();

        ConfigBuilder builder = ConfigBuilder.create()
            .setTitle(Component.translatable(Constant.I18n.CONFIG_TITLE_SERVER))
            .setSavingRunnable(() -> ConfigManager.getConfigHolder().save());
        builder.setGlobalized(true);
        builder.setGlobalizedExpanded(false);
        builder.transparentBackground();

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();

        {
            ConfigCategory generalCategory = builder.getOrCreateCategory(Component.translatable(Constant.I18n.CONFIG_CATEGORY_GENERAL));

            {
                SubCategoryBuilder behaviorSubCategory = entryBuilder
                    .startSubCategory(Component.translatable(Constant.I18n.CONFIG_CATEGORY_BEHAVIOR))
                    .setExpanded(true);

                behaviorSubCategory.add(
                    entryBuilder
                        .startBooleanToggle(Component.translatable(Constant.I18n.CONFIG_BRAKING_AFTER_SEPARATION), config.brakingAfterSeparation)
                        .setDefaultValue(true)
                        .setSaveConsumer(v -> config.brakingAfterSeparation = v)
                        .build()
                );
                behaviorSubCategory.add(
                    entryBuilder
                        .startIntSlider(Component.translatable(Constant.I18n.CONFIG_CART_SPACING), config.cartSpacing, 3, 10)
                        .setDefaultValue(5)
                        .setTooltip(Component.translatable(Constant.I18n.CONFIG_CART_SPACING_TOOLTIP))
                        .setSaveConsumer(v -> config.cartSpacing = v)
                        .build()
                );

                generalCategory.addEntry(behaviorSubCategory.build());
            }
        }

        return builder;
    }
}
