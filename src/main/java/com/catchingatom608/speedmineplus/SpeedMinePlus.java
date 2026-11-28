package com.catchingatom608.speedmineplus;

import com.catchingatom608.speedmineplus.modules.SpeedMineModule;
import com.catchingatom608.speedmineplus.settings.BlockHasteMapSetting;
import com.catchingatom608.speedmineplus.settings.ButtonSetting;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.gui.utils.SettingsWidgetFactory;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

public class SpeedMinePlus extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();

    // The new section in the Meteor module list.
    public static final Category CATEGORY = new Category("speed mine+");

    @Override
    public void onInitialize() {
        LOG.info("Initializing Speed Mine + by catchingatom608");

        // Custom setting widgets (buttons and the block exception list).
        SettingsWidgetFactory.registerCustomFactory(ButtonSetting.class, theme -> (table, setting) -> {
            ButtonSetting button = (ButtonSetting) setting;
            table.add(theme.button(button.label)).expandX().widget().action = button::click;
        });

        SettingsWidgetFactory.registerCustomFactory(BlockHasteMapSetting.class, theme -> (table, setting) -> {
            BlockHasteMapSetting blockMap = (BlockHasteMapSetting) setting;
            BlockHasteMapSetting.fillTable(theme, table.add(theme.table()).expandX().widget(), blockMap);
        });

        // Modules
        Modules.get().add(new SpeedMineModule());
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "com.catchingatom608.speedmineplus";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("catchingatom608", "speed-mine-plus");
    }
}
