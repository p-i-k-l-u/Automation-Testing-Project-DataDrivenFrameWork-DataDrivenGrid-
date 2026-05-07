package utilities;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.io.SAXReader;

public class XMLReader {

	private Document doc;
	private String fileName;

	public XMLReader(String fileName) {
		this.fileName = fileName;
		loadXML(); // Load XML once
	}

	// Load XML file and assign to doc
	private void loadXML() {
		SAXReader reader = new SAXReader();
		try {
			doc = reader.read(fileName);
		} catch (DocumentException e) {
			e.printStackTrace();
		}
	}

	public String getLocator(String locator) {
		String xpath = "//" + locator.replace(".", "/");

		if (doc == null) {
			throw new RuntimeException("XML not loaded properly.");
		}

		if (doc.selectSingleNode(xpath) == null) {
			throw new RuntimeException("Locator not found: " + xpath);
		}

		return doc.selectSingleNode(xpath).getText().trim();
	}
}