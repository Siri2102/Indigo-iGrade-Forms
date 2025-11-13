package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestDataClass {
    private static final Properties properties = new Properties();

    // Prevent instantiation
    private TestDataClass() {}

    static {
        try (InputStream input = TestDataClass.class.getClassLoader().getResourceAsStream("TestData.properties")) {
            if (input == null) {
                System.err.println("ERROR: Unable to find TestData.properties in classpath.");
            } else {
                properties.load(input);
            }
        } catch (IOException ex) {
            System.err.println("ERROR: Failed to load TestData.properties: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    /**
     * Gets a property value, or null if not found.
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Gets a property value, or the provided default if not found or empty.
     */
    public static String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        return (value == null || value.trim().isEmpty()) ? defaultValue : value;
    }
}
