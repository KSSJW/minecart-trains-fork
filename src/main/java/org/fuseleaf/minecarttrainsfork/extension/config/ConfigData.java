package org.fuseleaf.minecarttrainsfork.extension.config;

import org.fuseleaf.minecarttrainsfork.util.Constant;

import me.shedaniel.autoconfig.annotation.Config;

@Config(name = Constant.Extension.SERVER_CONFIG_NAME)
public class ConfigData implements me.shedaniel.autoconfig.ConfigData {

    public boolean brakingAfterSeparation = true;
    public int cartSpacing = 5;
}
