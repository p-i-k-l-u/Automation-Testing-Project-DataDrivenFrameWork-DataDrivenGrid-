package rough;

import utilities.JsonReader;
import utilities.XMLReader;

public class TestXML {

    public static void main(String[] args) {

        // Cross-platform path (important fix)
        String path = System.getProperty("user.dir") 
                + "/src/test/resources/locators/OR.xml";

        XMLReader xml = new XMLReader(path);
        

        // Store and print value (otherwise no output visible)
        String locator = xml.getLocator("homepage.header.username.css");
        System.out.println(locator);
        String locator2 = xml.getLocator("homepage.header.username.xpath");
        System.out.println(locator2);

        
    }
}