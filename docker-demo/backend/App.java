import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class App {
    public static void main(String[] args) throws Exception{
        System.out.println("backend started...");
        System.out.println("Mode: "+System.getenv("APP_ENV"));

        Path file = Path.of("/app/data/starts.txt");
        Files.createDirectories(file.getParent());
        Files.writeString(file, "started\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        System.out.println("Times started so far: " + Files.readAllLines(file).size());
    }
}
