package URL;
import java.net.URL;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
//lab 10: program to demonstrate the usage of openStream() method
public class OpenStreamExp {

    public static void main(String[] args) {

        try {

            URL url = new URL("https://www.google.com");

            InputStream inputStream = url.openStream();

            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);

            BufferedReader reader = new BufferedReader(inputStreamReader);

            System.out.println("Stream opened successfully.");
            System.out.println("URL: " + url);

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
