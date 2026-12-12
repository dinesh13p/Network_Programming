package URI;

// Lab 17:Program to Resoving relative URI
import java.net.URI;

public class REsolvingrelative {
    public static void main(String[] args) {
        try {
            URI base = new URI("https://example.com/");
            URI relative = new URI("images/logo.png");
            URI resolved = base.resolve(relative);

            System.out.println(resolved);


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}