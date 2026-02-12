package Challenge;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class fileReaderApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your file name to read : ");
        String fileName = input.nextLine();

        int read;

        try (FileReader reader = new FileReader(fileName)) {
            while ((read = reader.read()) != -1) {
                System.out.print((char) read);
            }
        } catch (FileNotFoundException exception) {
            System.out.printf("%s Not Found : ", fileName);
        } catch (IOException exception) {
            System.out.println("An error occurred : " + exception.getMessage());
        }

    }
}
