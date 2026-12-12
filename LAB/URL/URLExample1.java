package URL;
import java.net.URL;
import java.net.URLConnection;
// Lab 12: Program to specific header and specific min header field and orbitary header field
public class URLExample1 {
    public static void main(String[] args) {
        try{

            URL url = new URL("https://www.google.com");

            URLConnection conn = url.openConnection();
            System.out.println("Connection opened successfully.");
            System.out.println("Content Type: " + conn.getContentType());
            System.out.println("Content Length: " + conn.getContentLength());
            System.out.println("Last Modified: " + conn.getLastModified());
            System.out.println("Date: " + conn.getDate());
            System.out.println("Expiration: " + conn.getExpiration());
            System.out.println("Header Fields: " + conn.getHeaderField("Content Length"));
            System.out.println("Header Fields: " + conn.getHeaderField(1));

  
        }

        catch(Exception e){
            System.out.println("Error: ");
        }

    }
}
