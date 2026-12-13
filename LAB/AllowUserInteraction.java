import java.net.*;

public class AllowUserInteraction {
    public static void main(String[] args) throws Exception {

        URL url = new URL("https://example.com");
        URLConnection con = url.openConnection();

        // Set AllowUserInteraction
        con.setAllowUserInteraction(true);

        // Get AllowUserInteraction
        System.out.println("AllowUserInteraction: "
                + con.getAllowUserInteraction());
    }
}