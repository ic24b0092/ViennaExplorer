package org.viennaexplorer.viennaexplorer;

import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;

public class rss_reader {
    public static void main(String[] args) throws Exception {

        String url = "https://www.1000thingsmagazine.com/feed/";

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

        Document doc = factory.newDocumentBuilder().parse(url);

        NodeList articles = doc.getElementsByTagName("item");

        for (int i = 0; i < articles.getLength(); i++) {

            Element article = (Element) articles.item(i);

            String title = article.getElementsByTagName("title")
                    .item(0).getTextContent();

            System.out.println("Titel: " + title);

            NodeList categories = article.getElementsByTagName("category");

            for (int j = 0; j < categories.getLength(); j++) {
                System.out.println("Kategorie: " +
                        categories.item(j).getTextContent());
            }

            System.out.println("--------------------");
        }
    }
}