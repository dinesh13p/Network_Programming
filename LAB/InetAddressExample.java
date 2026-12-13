import java.net.InetAddress;
import java.net.UnknownHostException;

//lab2: program to test different types of InetAddress methods
public class InetAddressExample {
    public static void main(String[] args) {

        try {

            // 1. Loopback Address
            InetAddress address1 = InetAddress.getByName("127.0.0.1");
            if (address1.isLoopbackAddress()) {
                System.out.println(address1 + " This is loopback address");
            }

            // 2. Any Local Address
            InetAddress address2 = InetAddress.getByName("0.0.0.0");
            if (address2.isAnyLocalAddress()) {
                System.out.println(address2 + " This is any local address");
            }

            // 3. Link Local Address
            InetAddress address3 = InetAddress.getByName("169.254.1.1");
            if (address3.isLinkLocalAddress()) {
                System.out.println(address3 + " This is link local address");
            }

            // 4. Site Local Address
            InetAddress address4 = InetAddress.getByName("192.168.1.1");
            if (address4.isSiteLocalAddress()) {
                System.out.println(address4 + " This is site local address");
            }

            // 5. Multicast Address
            InetAddress address5 = InetAddress.getByName("224.0.0.1");
            if (address5.isMulticastAddress()) {
                System.out.println(address5 + " This is multicast address");
            }

            // 6. Multicast Global Address
            InetAddress address6 = InetAddress.getByName("239.1.1.1");
            if (address6.isMCGlobal()) {
                System.out.println(address6 + " This is multicast global address");
            }

            // 7. Multicast Link Local Address
            InetAddress address7 = InetAddress.getByName("224.0.0.1");
            if (address7.isMCLinkLocal()) {
                System.out.println(address7 + " This is multicast link local address");
            }

            // 8. Multicast Node Local Address
            InetAddress address8 = InetAddress.getByName("FF01::1");
            if (address8.isMCNodeLocal()) {
                System.out.println(address8 + " This is multicast node local address");
            }

            // 9. Multicast Site Local Address
            InetAddress address9 = InetAddress.getByName("FF05::1");
            if (address9.isMCSiteLocal()) {
                System.out.println(address9 + " This is multicast site local address");
            }

            // 10. Multicast Organization Local Address
            InetAddress address10 = InetAddress.getByName("FF08::1");
            if (address10.isMCOrgLocal()) {
                System.out.println(address10
                        + " This is multicast organization local address");
            }

        } catch (UnknownHostException e) {
            System.out.println("Error");
        }
    }
}