package model.elements;

import model.Utilities;

public class HeadingElement extends TagElement {
    private Element item;
    private int level;

    public HeadingElement(Element item, int level, String attributes) {
        super("h" + normalizeLevel(level), attributes);
        this.item = item == null ? new TextElement("") : item;
        this.level = normalizeLevel(level);
    }

    private static int normalizeLevel(int level) {
        if (level < 1) {
            return 1;
        }
        if (level > 6) {
            return 6;
        }
        return level;
    }

    public int getLevel() {
        return level;
    }

    public Element getItem() {
        return item;
    }

    @Override
    public String genHTML(int indentation) {
        return Utilities.spaces(indentation) + startTag() + item.genHTML(0).trim() + endTag();
    }
}
