package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Loads framework configuration from src/test/resources/config.properties.
 * Centralizing config here means no hardcoded URLs, timeouts, or test data
 * inside page objects or test classes.
 */
public class ConfigReader {

    private static final String CONFIG_PATH = "src/test/resources/config.properties";
    private static Properties properties;

    private ConfigReader() {
        // utility class - no instances
    }

    private static Properties getProperties() {
        if (properties == null) {
            properties = new Properties();
            try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
                properties.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("Unable to load config.properties from " + CONFIG_PATH, e);
            }
        }
        return properties;
    }

    public static String get(String key) {
        // A -D system property (e.g. set by the CI workflow, -Dbrowser=chrome)
        // always wins over the checked-in config.properties file.
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isEmpty()) {
            return systemValue.trim();
        }
        String value = getProperties().getProperty(key);
        if (value == null) {
            throw new RuntimeException("Missing config key: " + key);
        }
        return value.trim();
    }

    public static String get(String key, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isEmpty()) {
            return systemValue.trim();
        }
        return getProperties().getProperty(key, defaultValue).trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static String baseUrl() {
        return get("base.url");
    }
}
