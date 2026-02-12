import java.io.FileReader;
import java.io.IOException;

public class FileReading {
    public static void main(String[] args) {
        String fileName = "Course.txt";
        int output = 0;
        try(FileReader reader = new FileReader(fileName)) {
            do {
            output = reader.read();
                System.out.print((char) output);
            }while (output != -1);

        }catch (IOException e) {
            System.out.println("An error occurred "+ e.getMessage());
        }
    }
}
