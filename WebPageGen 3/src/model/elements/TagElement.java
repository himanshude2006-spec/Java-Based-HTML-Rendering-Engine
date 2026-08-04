package model.elements;

import model.Utilities;

public class TagElement implements Element {
    private static int nextId = 1;
    private static boolean idsEnabled = true;
    protected String tagName;
    protected String attributes;
    protected int id;

    public TagElement() {
        this("div", null);
    }

    public TagElement(String tagName, String attributes) {
        this.tagName = tagName == null || tagName.isBlank() ? "div" : tagName;
        this.attributes = attributes;
        this.id = nextId++;
    }

    public static void resetIds() {
        nextId = 1;
    }

    public static void enableId(boolean choice) {
        idsEnabled = choice;
    }

    public static boolean isIdEnabled() {
        return idsEnabled;
    }

    public int getId() {
        return id;
    }

    public String getTagName() {
        return tagName;
    }

    public String getAttributes() {
        return attributes;
    }

    protected String idText() {
        if (!idsEnabled) {
            return "";
        }
        return " id=\"" + tagName + id + "\"";
    }

    protected String attributeText() {
        if (attributes == null || attributes.isBlank()) {
            return "";
        }
        return " " + attributes.trim();
    }

    protected String startTag() {
        return "<" + tagName + idText() + attributeText() + ">";
    }

    protected String endTag() {
        return "</" + tagName + ">";
    }

    @Override
    public String genHTML(int indentation) {
        return Utilities.spaces(indentation) + startTag() + endTag();
    }
}
