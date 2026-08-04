package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import model.elements.AnchorElement;
import model.elements.HeadingElement;
import model.elements.ImageElement;
import model.layout.ListElement;
import model.layout.ParagraphElement;
import model.layout.TableElement;
import model.elements.TagElement;
import model.elements.TextElement;
import model.page.WebPage;

public class WebPageTests {
    @Test
    public void textElementCreatesIndentedText() {
        TextElement text = new TextElement("Hello");
        assertEquals("   Hello", text.genHTML(3));
    }

    @Test
    public void headingCreatesHtml() {
        TagElement.resetIds();
        TagElement.enableId(false);
        HeadingElement heading = new HeadingElement(new TextElement("Welcome"), 1, null);
        assertEquals("   <h1>Welcome</h1>", heading.genHTML(3));
    }

    @Test
    public void anchorCreatesHtml() {
        TagElement.resetIds();
        TagElement.enableId(false);
        AnchorElement anchor = new AnchorElement("https://example.com", "Example", null);
        assertEquals("   <a href=\"https://example.com\">Example</a>", anchor.genHTML(3));
    }

    @Test
    public void imageUsesIds() {
        TagElement.resetIds();
        TagElement.enableId(true);
        ImageElement image = new ImageElement("sample.jpg", 100, 80, "Sample", null);
        assertEquals("   <img id=\"img1\" src=\"sample.jpg\" width=\"100\" height=\"80\" alt=\"Sample\">", image.genHTML(3));
    }

    @Test
    public void paragraphContainsElements() {
        TagElement.resetIds();
        TagElement.enableId(false);
        ParagraphElement paragraph = new ParagraphElement(null);
        paragraph.addItem(new TextElement("Hello"));
        paragraph.addItem(new AnchorElement("https://example.com", "Link", null));
        String html = paragraph.genHTML(3);
        assertTrue(html.contains("<p>"));
        assertTrue(html.contains("Hello"));
        assertTrue(html.contains("<a href=\"https://example.com\">Link</a>"));
    }

    @Test
    public void listContainsItems() {
        TagElement.resetIds();
        TagElement.enableId(false);
        ListElement list = new ListElement(true, null);
        list.addItem(new TextElement("One"));
        list.addItem(new TextElement("Two"));
        String html = list.genHTML(3);
        assertTrue(html.contains("<ol>"));
        assertTrue(html.contains("One"));
        assertTrue(html.contains("Two"));
    }

    @Test
    public void tableTracksUtilization() {
        TagElement.resetIds();
        TagElement.enableId(false);
        TableElement table = new TableElement(2, 2, null);
        table.addItem(0, 0, new TextElement("A"));
        table.addItem(1, 1, new TextElement("B"));
        assertEquals(50.0, table.getUtilization(), 0.001);
    }

    @Test
    public void pageCreatesFullHtml() {
        TagElement.resetIds();
        TagElement.enableId(false);
        WebPage page = new WebPage("Demo");
        page.addElement(new HeadingElement(new TextElement("Hello"), 2, null));
        String html = page.getWebPageHTML(3);
        assertTrue(html.startsWith("<!doctype html>"));
        assertTrue(html.contains("<title>Demo</title>"));
        assertTrue(html.contains("<h2>Hello</h2>"));
    }

    @Test
    public void pageStatsCountElements() {
        WebPage page = new WebPage("Stats");
        TableElement table = new TableElement(2, 2, null);
        table.addItem(0, 0, new TextElement("A"));
        table.addItem(0, 1, new TextElement("B"));
        table.addItem(1, 0, new TextElement("C"));
        page.addElement(table);
        page.addElement(new ListElement(false, null));
        String stats = page.stats();
        assertTrue(stats.contains("List Count: 1"));
        assertTrue(stats.contains("Table Count: 1"));
        assertTrue(stats.contains("TableElement Utilization: 75.0"));
    }

    @Test
    public void pagesCompareByTitle() {
        WebPage first = new WebPage("Alpha");
        WebPage second = new WebPage("Beta");
        assertTrue(first.compareTo(second) < 0);
    }
}
