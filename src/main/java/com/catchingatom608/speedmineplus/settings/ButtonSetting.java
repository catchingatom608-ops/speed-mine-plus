package com.catchingatom608.speedmineplus.settings;

import meteordevelopment.meteorclient.settings.Setting;
import net.minecraft.nbt.NbtCompound;

import java.util.function.Consumer;

/**
 * A setting that is drawn as a clickable button instead of a value.
 */
public class ButtonSetting extends Setting<Void> {
    public final String label;
    private final Runnable action;

    public ButtonSetting(String name, String description, String label, Runnable action,
                         Consumer<Void> onChanged, Consumer<Setting<Void>> onModuleActivated,
                         meteordevelopment.meteorclient.settings.IVisible visible) {
        super(name, description, null, onChanged, onModuleActivated, visible);
        this.label = label;
        this.action = action;
    }

    public void click() {
        if (action != null) action.run();
    }

    @Override
    public String toString() {
        return label;
    }

    @Override
    protected Void parseImpl(String str) {
        return null;
    }

    @Override
    protected boolean isValueValid(Void value) {
        return true;
    }

    @Override
    protected NbtCompound save(NbtCompound tag) {
        return tag;
    }

    @Override
    protected Void load(NbtCompound tag) {
        return null;
    }

    public static class Builder extends SettingBuilder<Builder, Void, ButtonSetting> {
        private String label = "Click";
        private Runnable action;

        public Builder() {
            super(null);
        }

        public Builder label(String label) {
            this.label = label;
            return this;
        }

        public Builder action(Runnable action) {
            this.action = action;
            return this;
        }

        @Override
        public ButtonSetting build() {
            return new ButtonSetting(name, description, label, action, onChanged, onModuleActivated, visible);
        }
    }
}
