import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class HttpCookieManager {

    public static void main(String[] args) throws Exception {

        // CookieHandler is an abstract class used by CookieManager.

        // Cookie Manager
        CookieManager manager = new CookieManager();

        CookieHandler.setDefault(manager);

        URL url = new URL("https://facebook.com");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection(); 

        conn.setRequestMethod("GET");

        int response = conn.getResponseCode();
        System.out.println("Response Code: " + response);

        List<HttpCookie> cookies = manager.getCookieStore().getCookies();

        if (cookies.isEmpty()) {
            System.out.println("Cookie not found");
        } else {
            System.out.println("Cookies received:");

            for (HttpCookie cookie : cookies) {
                System.out.println(cookie);
            }
        }

        conn.disconnect();
    }
}
