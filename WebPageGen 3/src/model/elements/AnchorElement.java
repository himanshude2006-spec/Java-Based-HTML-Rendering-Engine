package model.elements;

import model.Utilities;

public class AnchorElement extends TagElement {
    private String linkText;
    private String url;

    public AnchorElement(String url, String linkText, String attributes) {
        super("a", attributes);
        this.url = url == null ? "" : url;
        this.linkText = linkText == null ? "" : linkText;
    }

    public String getLinkText() {
        return linkText;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String genHTML(int indentation) {
        String start = "<a" + idText() + " href=\"" + url + "\"" + attributeText() + ">";
        return Utilities.spaces(indentation) + start + linkText + "</a>";
    }
}
