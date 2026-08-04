package model.elements;

import model.Utilities;

public class TextElement implements Element {
    private String text;

    public TextElement(String text) {
        this.text = text == null ? "" : text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text == null ? "" : text;
    }

    @Override
    public String genHTML(int indentation) {
        return Utilities.spaces(indentation) + text;
    }
}
