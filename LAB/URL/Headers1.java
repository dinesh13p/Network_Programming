package URL;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.List;
public class Headers1 {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.google.com");

            URLConnection conn = url.openConnection();

            System.out.println("Connection opened successfully.");

            Map<String, List<String>> headers = conn.getHeaderFields();

            System.out.println("\nHeader Fields:");

            for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}