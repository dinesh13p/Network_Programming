package URI;

// lab 18: Program to implement URI method
import java.net.URI;

public class UtilityMethod {
    public static void main(String[] args) {
        try {
            URI base = new URI("https://example.com/");
            URI relative = new URI("images/logo.png");
            URI resolved = base.resolve(relative);
            System.out.println(resolved);

            System.out.println(base.equals(relative));
            System.out.println(resolved.hashCode());
            System.out.println(relative.compareTo(base));
            System.out.println(resolved.toString());
            System.out.println(resolved.toASCIIString());
            


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
