package rough;

import utilities.JsonReader;

public class TestJson {

    public static void main(String[] args) {

        String path = System.getProperty("user.dir") 
                + "/src/test/resources/locators/OR.json";

        JsonReader json = new JsonReader(path);

        String locator = json.getLocator("homepage.username.css");
        String locator2 = json.getLocator("homepage.username.xpath");


        System.out.println(locator);
        System.out.println(locator2);
    }
}