package URL;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
//lab 9: program to read data from URL using open connection
public class RetrieveData {
    public static void main(String[] args) {
        try{
            URL url = new URL("https://google.com");

            URLConnection conn = url.openConnection();

            InputStream inputStream = conn.getInputStream();

            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);

            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

            for(String line = bufferedReader.readLine(); 
                line != null; 
                line = bufferedReader.readLine())
            {
                System.out.println(line);
            }

        } catch(Exception e){
            System.out.println("Error: ");
        }
    }
}

