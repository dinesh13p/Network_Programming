
import java.net.http.HttpHeaders;
import java.util.Map;
import java.util.List;

public class HttpHeader {
    public static void main(String[] args) {

        Map<String, List<String>> headers = Map.of(
            "Content-Type", List.of("application/json"),
            "Accept", List.of("application/json"),
            "User-Agent", List.of("Java HTTP Client"),
            "Authorization", List.of("Bearer token123")
        );

        HttpHeaders httpHeaders = HttpHeaders.of(headers, (name, value) -> true);

        System.out.println("Content-Type: " + httpHeaders.firstValue("Content-Type").orElse("Not Found"));

        System.out.println("Accept: " + httpHeaders.firstValue("Accept").orElse("Not Found"));

        System.out.println("User-Agent: " + httpHeaders.firstValue("User-Agent").orElse("Not Found"));

        System.out.println("Authorization: " + httpHeaders.firstValue("Authorization").orElse("Not Found"));

        System.out.println("\nAll HTTP Headers:");
        httpHeaders.map().forEach((key, value) ->
            System.out.println(key + ": " + value)
        );
    }
}
