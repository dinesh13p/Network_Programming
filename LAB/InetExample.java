
//loop back address:device ko address
//Linklocal address: baira ko network ma navayera link local ma matra communicate garna milxa
//site local address: site beyond garera address forward gardaina
//multicast address: ekai time ma multiple device ma data pathauna milxa
//multicast: global, organization local, site local, link local, node local

//lab1: Implementing Inet adress class and its methods(4 methods)
//program to check Inet address(10 ota)
// InetAddress address = InetAddress.getByName("127.0.0.1");
//If(address.isLoopbackAddress()){
//System.out.println(address + "This is loopback address");}


//lab-1
import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetExample{
    public static void main(String[] args) {
        try{
            InetAddress address = InetAddress.getByName("www.example.com");
            //getbyname check address is valid or not

            System.out.println("Get by name: " + address.getHostName());
            System.out.println("Get Cannonical Host Name: " + address.getCanonicalHostName());
            //DNS server sanga magxa
            System.out.println("Get Address: " + address.getAddress());
            System.out.println("Get Host Address: " + address.getHostAddress());
            
        } 
        catch (UnknownHostException e) {
            System.out.println("Error");

        }
    }
}

