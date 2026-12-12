package Cookie;

import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

//lab - 21
public class HttpCookieManager {

    public static void main(String[] args) throws Exception{    
        //cookiehandler it is a abstract class used by cookie manager

        //cookie manager
        CookieManager manager = new CookieManager();
        
        manager.setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        CookieHandler.setDefault(manager);

        URL url = new URL("https://facebook.com");
        HttpURLConnection conn = (HttpURLConnection)url.openConnection();

        conn.setRequestMethod("GET");
        System.out.println("Response Code: " + conn.getResponseCode());

        conn.disconnect();

        manager.getCookieStore().add(new URI("https://facebook.com"), new HttpCookie("username", "Reetika"));

        if(manager.getCookieStore().getCookies().isEmpty()){
            System.out.println("No Cookie Stored");
        } else{
            for(HttpCookie cookie : manager.getCookieStore().getCookies())
              System.out.println(cookie.getName() + " = " + cookie.getValue());
        };

        // Remove all cookies
        manager.getCookieStore().removeAll();
        System.out.println("All cookies removed");
  
    }
   
}

//response cache, cache req = put ley call garxa, cache response = get ley call garxa
//program run , url req, aako req lae cache ma rakhni 
//url bata req garera cache ma rakhni , ani tei program garni feri
