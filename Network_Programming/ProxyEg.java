// WAP to connect to server using proxy address by client

import java.net.InetSocketAddress;

public class ProxyEg {
    public static void main(String[] args) {
        try{
            String proxyAddress = "192.168.1.100";
            int proxyPort = 8080;


            InetSocketAddress pSocket = new InetSocketAddress((ProxyAddress, proxyPort));
        }
    }
}