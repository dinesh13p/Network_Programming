package ProxyServer;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
//program to request client through http proxy
public class Example1 {
    public static void main(String[] args){
        try{

            Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("8.8.8.8" , 8080));

            URL url = new URL("https://www.google.com");

            URLConnection conn = url.openConnection(proxy);


        } catch(Exception e){
            System.out.println("Error: ");
        }
    }
}
//fb youtube nachalni google chalni garauni without thread