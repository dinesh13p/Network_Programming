package URL;

import java.net.MalformedURLException;
import java.net.URL;
//8: program to extract URL components
public class URLExample {
    public static void main(String[] args){
        try{
            // URL url = new URL("https://www.example.com:8080/index.html");
            URL url = new URL("https://admin:password@example.com/site/shop/products/item.html?categories=electronics&id=9876");

            System.out.println("URL: " + url.toString());
            System.out.println("Protocol: " + url.getProtocol());
            System.out.println("Host: " + url.getHost());
            System.out.println("Port: " + url.getPort());
            System.out.println("Path: " + url.getPath());
            System.out.println("Query: " + url.getQuery());
            System.out.println("File: " + url.getFile());
            System.out.println("Fragment: " + url.getRef());
            System.out.println("Authority: " + url.getAuthority());
            System.out.println("Default Port: " + url.getDefaultPort());
            System.out.println("User Info: " + url.getUserInfo());
        
        }catch(MalformedURLException e){
            System.out.println("Error: ");
        }
}
}


