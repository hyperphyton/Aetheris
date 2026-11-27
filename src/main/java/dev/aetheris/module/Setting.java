package dev.aetheris.module;

import java.util.Arrays;
import java.util.List;

public abstract class Setting {
    public final String key;
    public final String label;

    protected Setting(String key, String label) {
        this.key = key;
        this.label = label;
    }

    public static class NumberSetting extends Setting {
        private double value;
        public final double min, max, step;

        public NumberSetting(String key, String label, double value, double min, double max, double step) {
            super(key, label);
            this.value = value;
            this.min = min;
            this.max = max;
            this.step = step;
        }

        public double getValue() { return value; }
        public void setValue(double v) {
            this.value = Math.max(min, Math.min(max, v));
        }
    }

    public static class ModeSetting extends Setting {
        private int index;
        public final List<String> modes;

        public ModeSetting(String key, String label, String def, String... options) {
            super(key, label);
            this.modes = Arrays.asList(options);
            this.index = Math.max(0, this.modes.indexOf(def));
        }

        public String getMode() { return modes.get(index); }
        public boolean is(String mode) { return getMode().equalsIgnoreCase(mode); }
        public void cycle() { index = (index + 1) % modes.size(); }
        public void setMode(String m) {
            int idx = modes.indexOf(m);
            if (idx >= 0) index = idx;
        }
    }

    public static class BooleanSetting extends Setting {
        private boolean value;

        public BooleanSetting(String key, String label, boolean value) {
            super(key, label);
            this.value = value;
        }

        public boolean getValue() { return value; }
        public void setValue(boolean v) { this.value = v; }
        public void toggle() { this.value = !this.value; }
    }
}
