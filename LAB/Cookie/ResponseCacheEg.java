package Cookie;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.CacheRequest;
import java.net.CacheResponse;
import java.net.ResponseCache;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

public class ResponseCacheEg {

    public static void main(String[] args) {

        try {

            ResponseCache.setDefault(new MyCache());

            URL url = new URL("https://example.com");

            URLConnection conn = url.openConnection();

            InputStream inputStream = conn.getInputStream();

            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);

            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                System.out.println(line);
            }

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error: ");
        }
    }
}

class MyCache extends ResponseCache {

    @Override
    public CacheResponse get(URI uri, String method, Map<String, List<String>> headers) throws IOException {
        System.out.println("GET: checking cache for " + uri);

        return null;

    }

    public CacheRequest put(URI uri, URLConnection connection) throws IOException {
        System.out.println("PUT: checking cache for " + uri);

        return null;
    }

}

//get header rw body xuttauni
//pwd protected url ma req kasari garni , it have dif methods // setdo input, get do input, setdo output, get dooutput, let allowuser interaction, getallow uer interaction , set and get use cacheaa