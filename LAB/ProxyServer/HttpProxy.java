
package ProxyServer;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

public class HttpProxy {
    public static void main(String[] args) {

        try {
            // HTTP Proxy
            Proxy proxy = new Proxy(
                Proxy.Type.HTTP,
                new InetSocketAddress("192.168.1.10", 8080)
            );

            String[] websites = {
                "https://www.google.com",
                "https://www.facebook.com",
                "https://www.youtube.com"
            };

            for (String website : websites) {

                URL url = new URL(website);
                String host = url.getHost();

                if (host.contains("google.com")) {

                    System.out.println(website + " : ACCESS ALLOWED");

                    URLConnection conn = url.openConnection(proxy);
                    conn.connect();

                    System.out.println("Connection established.");

                } else if (host.contains("facebook.com") ||
                           host.contains("youtube.com")) {

                    System.out.println(website + " : ACCESS BLOCKED");

                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
