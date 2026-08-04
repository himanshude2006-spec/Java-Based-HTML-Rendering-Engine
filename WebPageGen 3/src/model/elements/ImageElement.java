package model.elements;

import model.Utilities;

public class ImageElement extends TagElement {
    private String imageURL;
    private int width;
    private int height;
    private String alt;

    public ImageElement(String imageURL, int width, int height, String alt, String attributes) {
        super("img", attributes);
        this.imageURL = imageURL == null ? "" : imageURL;
        this.width = Math.max(0, width);
        this.height = Math.max(0, height);
        this.alt = alt == null ? "" : alt;
    }

    public String getImageURL() {
        return imageURL;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public String getAlt() {
        return alt;
    }

    @Override
    public String genHTML(int indentation) {
        String html = "<img" + idText() + " src=\"" + imageURL + "\" width=\"" + width
                + "\" height=\"" + height + "\" alt=\"" + alt + "\"" + attributeText() + ">";
        return Utilities.spaces(indentation) + html;
    }
}
