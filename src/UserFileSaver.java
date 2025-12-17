import java.io.FileWriter;
import java.io.IOException;

public class UserFileSaver {
    public void save(User user, String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(UserFormatter.format(user));
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
