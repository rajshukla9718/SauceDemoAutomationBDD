package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Map;

public class DataManager {

    private static Map<String, Map<String, String>> users;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream is = DataManager.class
                    .getClassLoader()
                    .getResourceAsStream("testdata/users.json");

            if (is == null) {
                throw new RuntimeException("users.json file not found in resources/testdata folder");
            }

            users = mapper.readValue(is,
                    new TypeReference<Map<String, Map<String, String>>>() {
                    });

        } catch (Exception e) {
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    public static Map<String, String> getUser(String userType) {
        return users.get(userType);
    }
}