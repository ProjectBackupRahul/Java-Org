import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandling {
    public static void main(String[] args) {
        String fileName = "sample.txt";

        try {
            File file = new File(fileName);
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }

            BufferedWriter writer = new BufferedWriter(new FileWriter(file));
            writer.write("Hello Java File Handling");
            writer.newLine();
            writer.write("This is the second line.");
            writer.close();

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (IOException error) {
            System.out.println("File error: " + error.getMessage());
        }
    }
}
