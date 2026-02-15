// 156_3W6_A ***************************
package project;
import java.io.*;
import java.util.*;

class WriteFiles {
    private Formatter output;
    public void openTextFile(String fileName) {
        try {
            output = new Formatter(fileName);
        } catch (SecurityException ex) {
            System.err.println("You do not have write access to this file.");
        } catch (FileNotFoundException ex) {
            System.err.println("Error opening or creating file.");
        }
    }
    public void writeToFile(File s) {
        try {
            output.format(s + "\n");
            output.format("----------------------------------------\n");
        } catch (FormatterClosedException ex) {
            System.err.println("Error writing to file");
        }
    }
    public void closeFile() {
        if (output != null) {
            output.close();
        }
    }
}
