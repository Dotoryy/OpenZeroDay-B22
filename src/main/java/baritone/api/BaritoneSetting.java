package baritone.api;

import baritone.api.BaritoneSettings;
import baritone.pathing.SettingsUtil;
import intent.zeroday.util.ClientUtil;
import java.lang.reflect.Type;

public final class BaritoneSetting<T, N> {
    public transient T value;
    public transient T defaultValue;
    transient BaritoneSettings baritoneSettings;
    private static String b = "Cannot determine value type class from null";
    private transient N name;

    BaritoneSetting(BaritoneSettings baritoneSettings, Object target, Object target2, BaritoneSetting baritoneSetting) {
        this(baritoneSettings, target, target2);
    }

    private BaritoneSetting(BaritoneSettings baritoneSettings, Object value, Object name) {
        this.baritoneSettings = baritoneSettings;
        if (value == null) {
            throw new IllegalArgumentException(b);
        }
        this.value = (T)value;
        this.defaultValue = (T)value;
        this.name = (N)name;
    }

    public String toString() {
        return SettingsUtil.resolveString6(this);
    }

    public void reset() {
        this.value = this.defaultValue;
    }

    public Class<T> getValueClass() {
        return (Class<T>)ClientUtil.resolveClass((Type)this.getType());
    }

    public final Type getType() {
        return this.baritoneSettings.settingTypes.get(this);
    }

    static final Object resolveObject(BaritoneSetting baritoneSetting) {
        return baritoneSetting.name;
    }

    @Deprecated
    public final T getValue() {
        return this.value;
    }

    public final N getName() {
        return this.name;
    }
}

