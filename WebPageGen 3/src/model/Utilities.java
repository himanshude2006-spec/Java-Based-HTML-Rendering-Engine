package model;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Utilities {
    public static int DEFAULT_INDENTATION = 3;

    public static String spaces(int indentation) {
        if (indentation <= 0) {
            return "";
        }
        return " ".repeat(indentation);
    }

    public static String defaultSpaces(int times) {
        if (times <= 0) {
            return "";
        }
        return spaces(DEFAULT_INDENTATION * times);
    }

    public static void writeToFile(String filename, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(data);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
