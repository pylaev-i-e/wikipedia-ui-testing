package wikipedia.utils;

import java.time.Duration;
import java.util.ResourceBundle;

public final class Config {
    private static final ResourceBundle SETTINGS = ResourceBundle.getBundle("config");

    private Config() {
    }

    public static String get(String key) {
        return System.getProperty(key, SETTINGS.getString(key)).trim();
    }

    public static Duration timeout(String key) {
        return Duration.ofSeconds(Long.parseLong(get(key)));
    }
}
