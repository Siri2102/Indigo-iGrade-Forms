package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AppiumConfigReader {
    private static final Properties properties = new Properties();

    // Prevent instantiation
    private AppiumConfigReader() {}

    static {
        try (InputStream input = AppiumConfigReader.class.getClassLoader().getResourceAsStream("appium.properties")) {
            if (input == null) {
                System.err.println("ERROR: Unable to find appium.properties in classpath.");
            } else {
                properties.load(input);
            }
        } catch (IOException ex) {
            System.err.println("ERROR: Failed to load appium.properties: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    /**
     * Gets a property value, or null if not found.
     */
    public static String get(String key) {
        return properties.getProperty(key);
    }

    /**
     * Gets a property value, or the provided default if not found or empty.
     */
    public static String get(String key, String defaultValue) {
        String value = properties.getProperty(key);
        return (value == null || value.trim().isEmpty()) ? defaultValue : value;
    }
}
