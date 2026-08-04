package model.layout;

import model.Utilities;
import model.elements.Element;
import model.elements.TagElement;

public class TableElement extends TagElement {
    private Element[][] items;

    public TableElement(int rows, int columns, String attributes) {
        super("table", attributes);
        if (rows < 0 || columns < 0) {
            throw new IllegalArgumentException("Rows and columns must be non-negative");
        }
        items = new Element[rows][columns];
    }

    public void addItem(int rowIndex, int columnIndex, Element item) {
        checkPosition(rowIndex, columnIndex);
        items[rowIndex][columnIndex] = item;
    }

    public Element getItem(int rowIndex, int columnIndex) {
        checkPosition(rowIndex, columnIndex);
        return items[rowIndex][columnIndex];
    }

    public int getRows() {
        return items.length;
    }

    public int getColumns() {
        if (items.length == 0) {
            return 0;
        }
        return items[0].length;
    }

    public int getUsedCells() {
        int count = 0;
        for (Element[] row : items) {
            for (Element item : row) {
                if (item != null) {
                    count++;
                }
            }
        }
        return count;
    }

    public int getTotalCells() {
        return getRows() * getColumns();
    }

    public double getUtilization() {
        int total = getTotalCells();
        if (total == 0) {
            return 0.0;
        }
        return getUsedCells() * 100.0 / total;
    }

    private void checkPosition(int rowIndex, int columnIndex) {
        if (rowIndex < 0 || rowIndex >= getRows() || columnIndex < 0 || columnIndex >= getColumns()) {
            throw new IndexOutOfBoundsException("Invalid table position");
        }
    }

    @Override
    public String genHTML(int indentation) {
        StringBuilder html = new StringBuilder();
        html.append(Utilities.spaces(indentation)).append(startTag());
        for (int row = 0; row < getRows(); row++) {
            html.append("\n").append(Utilities.spaces(indentation + Utilities.DEFAULT_INDENTATION)).append("<tr>");
            for (int col = 0; col < getColumns(); col++) {
                html.append("<td>");
                Element item = items[row][col];
                if (item != null) {
                    html.append(item.genHTML(0).trim());
                }
                html.append("</td>");
            }
            html.append("</tr>");
        }
        html.append("\n").append(Utilities.spaces(indentation)).append(endTag());
        return html.toString();
    }
}
