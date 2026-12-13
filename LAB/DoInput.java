import java.net.*;

public class DoInput {
    public static void main(String[] args) throws Exception {

        URL url = new URL("https://example.com");
        URLConnection con = url.openConnection();

        // Set DoInput
        con.setDoInput(true);

        // Get DoInput
        System.out.println("DoInput: " + con.getDoInput());
    }
}
