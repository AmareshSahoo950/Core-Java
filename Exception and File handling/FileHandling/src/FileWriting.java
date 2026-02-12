import java.io.FileWriter;
import java.io.IOException;

public class FileWriting {
    public static void main(String[] args) {

        String fileName = "Course.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("This is my first test file which contain the list of courses.\n");

            for (int i = 0; i <100; i++) {
            writer.write('*');
            }
            writer.flush();
            System.out.println("File created successfully");
        } catch (IOException e) {
            System.out.printf("An error occured : %s", e.getMessage());
        }
    }
}