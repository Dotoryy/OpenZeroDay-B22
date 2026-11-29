package store.intent.zerodevelop.executor.settings;

import java.util.Arrays;
import java.util.List;
import store.intent.zerodevelop.executor.settings.Setting;

public class ModeSetting
extends Setting {
    public String current;
    public List<String> names;

    public ModeSetting(String name, String description, String current, String ... names) {
        super(name, description);
        this.current = current;
        this.names = Arrays.asList(names);
    }

    public String getCurrent() {
        return this.current;
    }

    public void setCurrent(String current) {
        this.current = current;
    }

    public void cycle() {
        int value = this.names.indexOf(this.current) + 1;
        this.setCurrent(value >= this.names.size() ? this.names.get(0) : this.names.get(value));
    }
}

