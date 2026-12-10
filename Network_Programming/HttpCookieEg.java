import java.net.HttpCookie;

public class HttpCookieEg {
    public static void main(String[] args) {
        HttpCookie cookie = new HttpCookie("username", "Dinesh");

        System.out.println("Cookie name: " + cookie.getName());
        System.out.println("Cookie value: " + cookie.getValue());

        cookie.setValue("Dinesh Poudel");
        System.out.println("Updated Cookie Value: " + cookie.getValue());

        cookie.setMaxAge(60);

        System.out.println("Cookie Age: " + cookie.getMaxAge());

        cookie.setDomain("http://example.com");

        System.out.println("Cookie Domain: " + cookie.getDomain());

        cookie.setPath("/admin");

        System.out.println("Cookie Path: " + cookie.getPath());

        cookie.setSecure(true);
        System.out.println("Cookie Secure: " + cookie.getSecure());

        System.out.println("Cookie Expired: " + cookie.hasExpired());

        cookie.setHttpOnly(true);
        System.out.println("Cookie HttpOnly: " + cookie.isHttpOnly());
    }
}
