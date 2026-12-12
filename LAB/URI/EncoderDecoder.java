package URI;
import java.net.URLEncoder;
import java.net.URLDecoder;

//lab 19:
public class EncoderDecoder {
    public static void main(String[] args) {
        try{

            String originalData = "Hello World";
            String encodedData = URLEncoder.encode(originalData,"UTF-8");
            System.out.println("Encoded Data: " + encodedData);
    
            String decodedData = URLDecoder.decode(encodedData,"UTF-8");
            System.out.println("Decoded Data: " + decodedData);
        }
        catch(Exception e){
            System.out.println("Error: ");
        }     
    }
}

//authenticator class lab-20:password protected site and call
//authenticator ma username and password kasari pass garni is assignment protected site lae access garni
//username  rw password pathaye si url bata request garni
