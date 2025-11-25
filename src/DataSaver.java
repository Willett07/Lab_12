import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        List<String> records = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        String continueInput;

        do {
            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter ID (6-digit number): ");
            String idInput = scanner.nextLine().trim();

            // Pad ID with zeros if needed
            int idNumber = Integer.parseInt(idInput);
            String id = String.format("%06d", idNumber);

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Year of Birth: ");
            int yearOfBirth = Integer.parseInt(scanner.nextLine());

            String record = String.format("%s, %s, %s, %s, %d", firstName, lastName, id, email, yearOfBirth);
            records.add(record);

            System.out.print("Add another record? (yes/no): ");
            continueInput = scanner.nextLine().trim().toLowerCase();

        } while (continueInput.equals("yes"));

        // Ask user for filename
        System.out.print("Enter filename to save (with .csv extension): ");
        String filename = scanner.nextLine();

        try (FileWriter fw = new FileWriter("src/" + filename)) {
            for (String rec : records) {
                fw.write(rec + "\n");
            }
            System.out.println("Data saved to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }

        scanner.close();
    }
}