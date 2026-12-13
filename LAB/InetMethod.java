import java.net.InetAddress;
import java.net.UnknownHostException;
import java.io.IOException;
//lab 3 program to test address reachability and object methods
public class InetMethod {
    public static void main(String[] args) {
        try {

            InetAddress address = InetAddress.getByName("127.0.0.1");
            InetAddress add1 = InetAddress.getByName("127.0.0.1");

            System.out.println(address.equals(add1));
            System.out.println(address.hashCode());
            System.out.println(address.toString());
            System.out.println(address.isReachable(5000));

        }

        catch (UnknownHostException e) {
            System.out.println("Unknown host");
        }

        catch (IOException e) {
            System.out.println("Error while checking reachability");
        }
    }
}