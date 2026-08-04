package app;

import model.elements.AnchorElement;
import model.elements.HeadingElement;
import model.layout.ListElement;
import model.layout.ParagraphElement;
import model.layout.TableElement;
import model.elements.TagElement;
import model.elements.TextElement;
import model.page.WebPage;

public class Main {
    public static void main(String[] args) {
        TagElement.resetIds();
        TagElement.enableId(true);

        WebPage page = new WebPage("Sample Page");
        page.addElement(new HeadingElement(new TextElement("WebPageGen"), 1, null));

        ParagraphElement paragraph = new ParagraphElement(null);
        paragraph.addItem(new TextElement("This page was generated with Java."));
        paragraph.addItem(new AnchorElement("https://example.com", "Example Link", null));
        page.addElement(paragraph);

        ListElement list = new ListElement(false, null);
        list.addItem(new TextElement("Headings"));
        list.addItem(new TextElement("Paragraphs"));
        list.addItem(new TextElement("Lists and tables"));
        page.addElement(list);

        TableElement table = new TableElement(2, 2, "border=\"1\"");
        table.addItem(0, 0, new TextElement("Java"));
        table.addItem(0, 1, new TextElement("HTML"));
        table.addItem(1, 0, new TextElement("Pages"));
        table.addItem(1, 1, new TextElement("Elements"));
        page.addElement(table);

        String html = page.getWebPageHTML(3);
        page.writeToFile("output.html", 3);
        System.out.println(html);
        System.out.println();
        System.out.println(page.stats());
    }
}
