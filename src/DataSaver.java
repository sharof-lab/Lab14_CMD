import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class DataSaver {

    public static void main(String[] args) {

        // Variables
        ArrayList<String> records = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        String firstName = "";
        String lastName = "";
        String idNumber = "";
        String email = "";
        int yearOfBirth = 0;

        boolean done = false;

        // 1. Loop to Collect Data
        do {
            System.out.println("\n--- Enter Record Details ---");

            // Collect data using SafeInput
            firstName = SafeInput.getNonZeroLenString(in, "Enter First Name");
            lastName = SafeInput.getNonZeroLenString(in, "Enter Last Name");

            // We treat ID as a string to preserve leading zeros (e.g., "000001")
            idNumber = SafeInput.getRegExString(in, "Enter ID (6 digits)", "\\d{6}");

            email = SafeInput.getNonZeroLenString(in, "Enter Email");
            yearOfBirth = SafeInput.getRangedInt(in, "Enter Year of Birth", 1000, 9999);

            // Create CSV string
            String csvRecord = String.format("%s, %s, %s, %s, %d", firstName, lastName, idNumber, email, yearOfBirth);

            // Add to ArrayList
            records.add(csvRecord);

            // Ask to continue
            done = SafeInput.getYNConfirm(in, "Are you done entering records?");

        } while (!done);

        // 2. Prompt for Filename
        String fileName = SafeInput.getNonZeroLenString(in, "Enter the name of the file to save (no extension needed)");

        // Append .csv if the user didn't type it
        if (!fileName.endsWith(".csv")) {
            fileName += ".csv";
        }

        // 3. Save to File in src directory
        // Construct the path to the src directory
        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\" + fileName);

        try {
            // Create the stream and write the data
            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

            for(String rec : records) {
                writer.write(rec, 0, rec.length());
                writer.newLine(); // Add new line after each record
            }
            writer.close();
            System.out.println("Data file written successfully to: " + file.toAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
