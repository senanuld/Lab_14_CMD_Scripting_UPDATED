import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Paths;

public class FileInspector_Updated {

    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();

        chooser.setCurrentDirectory(new File(Paths.get("src").toAbsolutePath().toString()));

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            if (selectedFile != null) {
                processFile(selectedFile);
            }
        } else {
            System.out.println("No file selected.");
        }
    }

    private static void processFile(File file) {
        String fileName = file.getName();
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        System.out.println("--- File Content ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line); // Echo line to screen
                lineCount++;
                charCount += line.length();
                String[] words = line.split("\\s+"); // Split by one or more whitespace characters
                wordCount += words.length;
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("\n--- Summary Report ---");
        System.out.println("File Name: " + fileName);
        System.out.println("Number of Lines: " + lineCount);
        System.out.println("Number of Words: " + wordCount);
        System.out.println("Number of Characters: " + charCount);
    }
}
