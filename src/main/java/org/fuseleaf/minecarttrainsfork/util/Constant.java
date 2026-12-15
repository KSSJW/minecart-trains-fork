package org.fuseleaf.minecarttrainsfork.util;

public class Constant {

    private Constant() {}

    public static final class Core {

        public static final String MOD_ID = "minecart-trains-fork";
    }

    public static final class Extension {

        public static final String AUTO_CONFIG_CLASS_NAME = "me.shedaniel.autoconfig.AutoConfig";
        public static final String SERVER_CONFIG_NAME = "minecart-trains-fork-server";
        public static final String CLIENT_CONFIG_NAME = "minecart-trains-fork-client";
    }

    public static final class I18n {

        public static final String TOAST_API_NOT_FOUND_TITLE = "toast.minecart-trains-fork.api_not_found.title";
        public static final String TOAST_API_NOT_FOUND_DESC = "toast.minecart-trains-fork.api_not_found.desc";

        public static final String MESSAGE_CHAINING_STARTED = "message.minecart-trains-fork.chaining_started";
        public static final String MESSAGE_CHAINING_CLEARED = "message.minecart-trains-fork.chaining_cleared";
        public static final String MESSAGE_INVALID_CHAINING = "message.minecart-trains-fork.invalid_chaining";

        public static final String SCREEN_CONFIG_ENTRY_SCREEN_TITLE = "screen.minecart-trains-fork.config_entry_screen.title";
        public static final String SCREEN_CONFIG_ENTRY_SCREEN_SERVER = "screen.minecart-trains-fork.config_entry_screen.server";
        public static final String SCREEN_CONFIG_ENTRY_SCREEN_CLIENT = "screen.minecart-trains-fork.config_entry_screen.client";
        public static final String SCREEN_CONFIG_ENTRY_SCREEN_CANCEL = "screen.minecart-trains-fork.config_entry_screen.cancel";

        public static final String SCREEN_ILLEGAL_OPERATION_SCREEN_TITLE = "screen.minecart-trains-fork.illegal_operation_screen.title";
        public static final String SCREEN_ILLEGAL_OPERATION_SCREEN_DESC = "screen.minecart-trains-fork.illegal_operation_screen.desc";
        public static final String SCREEN_ILLEGAL_OPERATION_SCREEN_YES = "screen.minecart-trains-fork.illegal_operation_screen.yes";
        public static final String SCREEN_ILLEGAL_OPERATION_SCREEN_NO = "screen.minecart-trains-fork.illegal_operation_screen.no";

        public static final String CONFIG_TITLE_SERVER = "text.autoconfig.minecart-trains-fork-server.title";
        public static final String CONFIG_TITLE_CLIENT = "text.autoconfig.minecart-trains-fork-client.title";

        public static final String CONFIG_CATEGORY_GENERAL = "text.autoconfig.minecart-trains-fork-server.category.general";
        public static final String CONFIG_CATEGORY_BEHAVIOR = "minecart-trains-fork.config.category.behavior";
        public static final String CONFIG_CATEGORY_CHAIN = "text.autoconfig.minecart-trains-fork-client.option.showChain.@PrefixText";
        public static final String CONFIG_CATEGORY_HEAD_PARTICLE = "text.autoconfig.minecart-trains-fork-client.option.showHeadParticle.@PrefixText";
        public static final String CONFIG_CATEGORY_LINK_PARTICLE = "text.autoconfig.minecart-trains-fork-client.option.showLinkParticle.@PrefixText";
        public static final String CONFIG_CATEGORY_NOTICE = "text.autoconfig.minecart-trains-fork-client.option.showNotice.@PrefixText";

        public static final String CONFIG_BRAKING_AFTER_SEPARATION = "text.autoconfig.minecart-trains-fork-server.option.brakingAfterSeparation";
        public static final String CONFIG_CART_SPACING = "text.autoconfig.minecart-trains-fork-server.option.cartSpacing";
        public static final String CONFIG_CART_SPACING_TOOLTIP = "text.autoconfig.minecart-trains-fork-server.option.cartSpacing.@Tooltip";

        public static final String CONFIG_SHOW_CHAIN = "text.autoconfig.minecart-trains-fork-client.option.showChain";

        public static final String CONFIG_SHOW_HEAD_PARTICLE = "text.autoconfig.minecart-trains-fork-client.option.showHeadParticle";

        public static final String CONFIG_SHOW_LINK_PARTICLE = "text.autoconfig.minecart-trains-fork-client.option.showLinkParticle";

        public static final String CONFIG_SHOW_NOTICE = "text.autoconfig.minecart-trains-fork-client.option.showNotice";
    }
}
