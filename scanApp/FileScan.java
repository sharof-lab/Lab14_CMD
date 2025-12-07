import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

////**///
public class FileScan {
    public static void main(String[] args) {

        // -----------------------------------------------------------
        // CHECK: Are there Command Line Arguments?
        // -----------------------------------------------------------
        if (args.length > 0) {
            // Get the filename from the first argument
            String fileName = args[0];
            File file = new File(fileName);

            System.out.println("Command Line Argument Detected: " + fileName);

            if (file.exists()) {
                // Call the helper method to scan the file
                processFile(file);
            } else {
                System.out.println("Error: File not found (" + fileName + ")");
                System.out.println("Make sure the file is in the correct directory.");
            }
        }
        // -----------------------------------------------------------
        // NO ARGUMENTS: Launch JFileChooser
        // -----------------------------------------------------------
        else {
            System.out.println("No arguments provided. Launching GUI...");

            JFileChooser chooser = new JFileChooser();
            File workingDirectory = new File(System.getProperty("user.dir"));

            // Set chooser to start in the current project directory
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                // Call the helper method to scan the file
                processFile(selectedFile);
            } else {
                System.out.println("File selection cancelled.");
            }
        }
    }

    /**
     * Helper method that handles the actual reading and counting.
     * This allows us to reuse the code for both CMD Line and GUI inputs.
     */
    private static void processFile(File file) {
        Path path = file.toPath();
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        System.out.println("\nProcessing File: " + file.getName());
        System.out.println("-----------------------------------------");

        try (InputStream in = new BufferedInputStream(Files.newInputStream(path));
             BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {

            String line = reader.readLine();
            while (line != null) {
                // Echo the line to console
                System.out.println(line);

                lineCount++;
                charCount += line.length();

                if (!line.trim().isEmpty()) {
                    String[] words = line.split("\\s+");
                    wordCount += words.length;
                }

                line = reader.readLine();
            }

            // Print Summary
            System.out.println("\n================================");
            System.out.println("        SUMMARY REPORT          ");
            System.out.println("================================");
            System.out.println("File Name:    " + file.getName());
            System.out.println("Total Lines:  " + lineCount);
            System.out.println("Total Words:  " + wordCount);
            System.out.println("Total Chars:  " + charCount);

        } catch (FileNotFoundException e) {
            System.out.println("File not found error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O Exception: " + e.getMessage());
        }
    }
}