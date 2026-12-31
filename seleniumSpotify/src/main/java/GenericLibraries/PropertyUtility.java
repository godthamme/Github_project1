package GenericLibraries;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Generic utility: reads values from config.properties on the classpath (src/main/resources) */
public class PropertyUtility {

    private static final String FILE_NAME = "config.properties";
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = PropertyUtility.class.getClassLoader().getResourceAsStream(FILE_NAME)) {
            if (is == null) {
                throw new RuntimeException(FILE_NAME + " not found on classpath");
            }
            PROPS.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load " + FILE_NAME, e);
        }
    }

    private PropertyUtility() {
    }

    public static String get(String key) {
        String value = PROPS.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Key not found in config.properties: " + key);
        }
        return value.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}