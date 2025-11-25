import javax.swing.*;
import java.io.*;

public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("src")); // Open in src directory
        int result = chooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            String fileName = selectedFile.getName();
            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("Selected file: " + fileName);

            try (BufferedReader br = new BufferedReader(new FileReader(selectedFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    // Print each line
                    System.out.println(line);

                    // Count lines
                    lineCount++;

                    // Count words
                    String[] words = line.trim().split("\\s+");
                    if (!line.trim().isEmpty()) {
                        wordCount += words.length;
                    }

                    // Count characters
                    charCount += line.length();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            // Output summary
            System.out.println("\nFile Summary:");
            System.out.println("Filename: " + fileName);
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);
        } else {
            System.out.println("File selection cancelled.");
        }
    }
}