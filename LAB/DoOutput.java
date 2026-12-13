import java.net.*;

public class DoOutput {
    public static void main(String[] args) throws Exception {

        URL url = new URL("https://example.com");
        URLConnection con = url.openConnection();

        // Set DoOutput
        con.setDoOutput(true);

        // Get DoOutput
        System.out.println("DoOutput: " + con.getDoOutput());
    }
}