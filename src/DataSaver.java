import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class DataSaver {


    private static int idCounter = 1;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        File workingDirectory = new File(System.getProperty("user.dir"));

        File file = new File(workingDirectory, "src/data.txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            System.out.println("Enter data to save to file (type 'exit' to quit):");

            while (true) {
                String userInput = scanner.nextLine();
                if ("exit".equalsIgnoreCase(userInput)) {
                    break;
                }

                writer.write(userInput);
                writer.newLine();
            }

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            scanner.close();

        }
    }

}
