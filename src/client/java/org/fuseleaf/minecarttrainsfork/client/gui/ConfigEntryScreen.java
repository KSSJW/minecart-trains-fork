package org.fuseleaf.minecarttrainsfork.client.gui;

import org.fuseleaf.minecarttrainsfork.client.extension.config.ClientConfigData;
import org.fuseleaf.minecarttrainsfork.client.extension.config.ConfigGuiBuilder;
import org.fuseleaf.minecarttrainsfork.util.Constant;

import me.shedaniel.autoconfig.AutoConfigClient;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Button.Builder;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class ConfigEntryScreen extends Screen {

    private final Screen parent;

    public ConfigEntryScreen(Screen parent) {
        super(Component.literal(""));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int w = this.width;
        int h = this.height;

        boolean inWorld = this.minecraft.level != null && this.minecraft.player != null;
        boolean isMultiplayerWorld = inWorld && this.minecraft.getCurrentServer() != null;

        Component title = Component.translatable(Constant.I18n.SCREEN_CONFIG_ENTRY_SCREEN_TITLE);
        this.addRenderableWidget(
            new StringWidget(
                w / 2 - this.font.width(title) / 2,
                h / 3,
                this.font.width(title),
                this.font.lineHeight,
                title,
                this.font
            )
        );

        MutableComponent serverComponent = Component.translatable(Constant.I18n.SCREEN_CONFIG_ENTRY_SCREEN_SERVER);
        Builder<?> serverButtonBuilder = Button.builder(
            isMultiplayerWorld ? serverComponent.withStyle(ChatFormatting.RED) : serverComponent.withStyle(ChatFormatting.GREEN),
            button -> {
                if (isMultiplayerWorld) {
                    this.minecraft.gui.setScreen(IllegalOperationScreen.get(this));
                } else {
                    this.minecraft.gui.setScreen(ConfigGuiBuilder.getServer().setParentScreen(this).build());
                }
            }
        );
        serverButtonBuilder.bounds(w / 2 - 50, h / 2, 100, 20);
        this.addRenderableWidget(serverButtonBuilder.build());

        MutableComponent clientComponent = Component.translatable(Constant.I18n.SCREEN_CONFIG_ENTRY_SCREEN_CLIENT);
        Builder<?> clientButtonBuilder = Button.builder(
            clientComponent.withStyle(ChatFormatting.GREEN),
            button -> {
                this.minecraft.gui.setScreen(AutoConfigClient.getConfigScreen(ClientConfigData.class, this).get());
            }
        );
        clientButtonBuilder.bounds(w / 2 - 50, h / 2 + 25, 100, 20);
        this.addRenderableWidget(clientButtonBuilder.build());

        Component cancelComponent = Component.translatable(Constant.I18n.SCREEN_CONFIG_ENTRY_SCREEN_CANCEL);
        Builder<?> cancelButtonBuilder = Button.builder(
            cancelComponent,
            button -> {
                this.minecraft.gui.setScreen(parent);
            }
        );
        cancelButtonBuilder.bounds(w / 2 - 50, h / 2 + 50, 100, 20);
        this.addRenderableWidget(cancelButtonBuilder.build());
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(parent);
    }
}
