package JavaDOMParser;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import java.io.File;

public class JavaDOMParser {
   public static void main(String[] args) {
    try {
        // Step 1: Create a factory to make a parser
        System.out.println("Creating XML parser...");
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        // Step 2: Create the parser
        DocumentBuilder builder = factory.newDocumentBuilder();
        // Step 3: Parse the XML file
        System.out.println("Reading books.xml file...");
        Document document = builder.parse(new File("books.xml"));
        // Step 4: Clean up the document
        document.getDocumentElement().normalize();
        // Step 5: Get all the "book" elements
        System.out.println("\nFinding all books...\n");
        NodeList bookList =
        document.getElementsByTagName("book");
        System.out.println("Total books found: " +
        bookList.getLength());
        System.out.println("========================================");
        // Step 6: Loop through each book and print its information
        for (int i = 0; i < bookList.getLength(); i++) {
            Node bookNode = bookList.item(i);
            if (bookNode.getNodeType() == Node.ELEMENT_NODE) {
            Element bookElement = (Element) bookNode;
            // Get the category attribute
            String category =
            bookElement.getAttribute("category");
            // Get the text content of child elements
            String title = getElementText(bookElement, "title");
            String author = getElementText(bookElement, "author");
            String year = getElementText(bookElement, "year");
            String price = getElementText(bookElement, "price");
            // Print everything
            System.out.println("\nBook #" + (i + 1));
            System.out.println(" Category: " + category);
            System.out.println(" Title: " + title);
            System.out.println(" Author: " + author);
            System.out.println(" Year: " + year);
            System.out.println(" Price: $" + price);
            System.out.println("---------------------------------------");
            }
        }
        System.out.println("\nDone! Successfully read all books.");
        } catch (Exception e) {
            System.out.println("Oops! Something went wrong:");
            e.printStackTrace();
        }
   }
   // Helper method to get text from an element
    private static String getElementText(Element parent, String tagName) {
        NodeList nodeList = parent.getElementsByTagName(tagName);
        if (nodeList != null && nodeList.getLength() > 0) {
            Node node = nodeList.item(0);
            if (node != null && node.getFirstChild() != null) {
                return node.getFirstChild().getNodeValue();
            }
        }
        return "Not found";
    }
}
   