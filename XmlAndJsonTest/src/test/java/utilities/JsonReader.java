package utilities;

import java.io.File;
import java.nio.file.Files;

import com.jayway.jsonpath.JsonPath;

public class JsonReader {

    private File jsonFile;
    public String fileName;

    public JsonReader(String fileName) {
        this.fileName = fileName;
    }

    public String getLocator(String locator) {

        try {
            jsonFile = new File(fileName);

            String content = new String(Files.readAllBytes(jsonFile.toPath()));

            return JsonPath.parse(content)
                    .read("$.locators." + locator)
                    .toString();

        } catch (Exception e) {
            throw new RuntimeException("Error reading JSON: " + locator, e);
        }
    }
}