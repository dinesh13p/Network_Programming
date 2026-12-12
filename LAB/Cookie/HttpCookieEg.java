package Cookie;

import java.net.HttpCookie;
//lab 20
public class HttpCookieEg {
    public static void main(String[] args) {
        HttpCookie cookie = new HttpCookie("username" , "Reetika");

        System.out.println(cookie.getValue());

        cookie.setValue("Bobina");
        System.out.println("Updated Value : " + cookie.getValue());


        cookie.setMaxAge(60);
        System.out.println("Cookie max age: " + cookie.getMaxAge());

        cookie.setDomain("www.example.com");
        System.out.println("Cookie domain: " + cookie.getDomain());
            
        cookie.setPath("/admin)");
        System.out.println("Cookie path: " + cookie.getPath());

        // Set secure property
        cookie.setSecure(true);
        System.out.println("Secure: " + cookie.getSecure());

    }
}
