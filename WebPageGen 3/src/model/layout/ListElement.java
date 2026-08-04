package model.layout;

import model.Utilities;
import model.elements.Element;
import model.elements.TagElement;

import java.util.ArrayList;
import java.util.List;

public class ListElement extends TagElement {
    private ArrayList<Element> items;
    private boolean orderedList;

    public ListElement(boolean orderedList, String attributes) {
        super(orderedList ? "ol" : "ul", attributes);
        this.orderedList = orderedList;
        this.items = new ArrayList<>();
    }

    public void addItem(Element item) {
        if (item != null) {
            items.add(item);
        }
    }

    public boolean isOrderedList() {
        return orderedList;
    }

    public List<Element> getItems() {
        return new ArrayList<>(items);
    }

    @Override
    public String genHTML(int indentation) {
        StringBuilder html = new StringBuilder();
        html.append(Utilities.spaces(indentation)).append(startTag());
        for (Element item : items) {
            html.append("\n").append(Utilities.spaces(indentation + Utilities.DEFAULT_INDENTATION)).append("<li>");
            html.append("\n").append(item.genHTML(indentation + Utilities.DEFAULT_INDENTATION * 2));
            html.append("\n").append(Utilities.spaces(indentation + Utilities.DEFAULT_INDENTATION)).append("</li>");
        }
        html.append("\n").append(Utilities.spaces(indentation)).append(endTag());
        return html.toString();
    }
}
