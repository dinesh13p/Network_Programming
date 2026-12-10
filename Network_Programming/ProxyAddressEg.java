import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;

public class ProxyAddressEg {

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java ProxyAddressEg <proxy-host> <proxy-port> <server-url>");
            return;
        }

        try {
            String proxyHost = args[0];
            int proxyPort = Integer.parseInt(args[1]);
            URL serverUrl = URI.create(args[2]).toURL();

            Proxy proxy = new Proxy(
                    Proxy.Type.HTTP,
                    new InetSocketAddress(proxyHost, proxyPort));
            URLConnection connection = serverUrl.openConnection(proxy);

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
