package utilities;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.*;
import java.util.Properties;

public class ConfigReader {
    private static Properties loadProperties() {
        String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata" + File.separator + "testdata.properties";
        Properties properties = new Properties();
        try (FileInputStream fileInputStream = new FileInputStream(path)){
            properties.load(fileInputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties file: ", e);
        }
        return properties;
    }

    public static String getKey(String key) {
        return loadProperties().getProperty(key);
    }

    public static Config loadYaml() {
        String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "yaml" + File.separator + "config.yaml";
        try {
            ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
            return mapper.readValue(new File(path), Config.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load YAML config", e);
        }
    }
}
