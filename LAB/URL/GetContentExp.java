package URL;
// Lab 11: Program to demonstrate the usage of getContent() method
import java.net.URL;

public class GetContentExp {
    public static void main(String[] args) {

        try {

            URL url = new URL("https://www.google.com");

            Object content = url.getContent();

            System.out.println("Content retrieved successfully.");
            System.out.println("URL: " + url);
            System.out.println("Content Type: " + content.getClass());
            System.out.println("Content: " + content);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
