package model.page;

import model.Utilities;
import model.elements.Element;
import model.layout.ListElement;
import model.layout.ParagraphElement;
import model.layout.TableElement;

import java.util.ArrayList;
import java.util.List;

public class WebPage implements Comparable<WebPage> {
    private ArrayList<Element> elements;
    private String title;

    public WebPage(String title) {
        this.title = title == null ? "" : title;
        this.elements = new ArrayList<>();
    }

    public void addElement(Element element) {
        if (element != null) {
            elements.add(element);
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public List<Element> getElements() {
        return new ArrayList<>(elements);
    }

    public String getWebPageHTML(int indentation) {
        String spaces = Utilities.spaces(indentation);
        String innerSpaces = Utilities.spaces(indentation * 2);
        StringBuilder html = new StringBuilder();
        html.append("<!doctype html>\n");
        html.append("<html>\n");
        html.append(spaces).append("<head>\n");
        html.append(innerSpaces).append("<meta charset=\"utf-8\"/>\n");
        html.append(innerSpaces).append("<title>").append(title).append("</title>\n");
        html.append(spaces).append("</head>\n");
        html.append(spaces).append("<body>");
        for (Element element : elements) {
            html.append("\n").append(element.genHTML(indentation));
        }
        html.append("\n").append(spaces).append("</body>\n");
        html.append("</html>");
        return html.toString();
    }

    public void writeToFile(String filename, int indentation) {
        Utilities.writeToFile(filename, getWebPageHTML(indentation));
    }

    public String stats() {
        int listCount = 0;
        int paragraphCount = 0;
        int tableCount = 0;
        int usedCells = 0;
        int totalCells = 0;

        for (Element element : elements) {
            if (element instanceof ListElement) {
                listCount++;
            }
            if (element instanceof ParagraphElement) {
                paragraphCount++;
            }
            if (element instanceof TableElement) {
                tableCount++;
                TableElement table = (TableElement) element;
                usedCells += table.getUsedCells();
                totalCells += table.getTotalCells();
            }
        }

        double utilization = totalCells == 0 ? 0.0 : usedCells * 100.0 / totalCells;
        return "List Count: " + listCount + "\n"
                + "Paragraph Count: " + paragraphCount + "\n"
                + "Table Count: " + tableCount + "\n"
                + "TableElement Utilization: " + utilization;
    }

    @Override
    public int compareTo(WebPage other) {
        if (other == null) {
            return 1;
        }
        return title.compareTo(other.title);
    }

    @Override
    public String toString() {
        return title;
    }
}
