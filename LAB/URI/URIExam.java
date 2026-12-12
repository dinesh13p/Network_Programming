package URI;
import java.net.URI;
//lab 16: program to extract part of uri
public class URIExam {
    public static void main(String[] args){
        try{
         URI uri = new URI("https://admin:password@example.com/site/shop/products/item.html?categories=electronics&id=9876");
         System.out.println("Get Scheme: " + uri.getScheme());
         System.out.println("Get Specific Port: " + uri.getSchemeSpecificPart());
         System.out.println("Get Fragment: " + uri.getFragment());
         System.out.println("Get Raw Fragment: " + uri.getRawFragment());
         System.out.println("Get Raw Authority: " + uri.getRawAuthority());

         System.out.println("Get Host: " + uri.getHost());
         System.out.println("Get Path: " + uri.getPath());
         System.out.println("Get Port: " + uri.getPort());
         System.out.println("Get Query: " + uri.getQuery());
         System.out.println("Get UserInfo: " + uri.getUserInfo());
        }

        catch(Exception e){
            System.out.println("Error: ");

        }
    }      
}
