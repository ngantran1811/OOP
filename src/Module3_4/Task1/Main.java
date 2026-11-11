import java.io.*;
import java.net.*;

public class Main {
    public static void main(String[] args) {
        // first, create the url
        URL myUrl;
        try {
            myUrl = new URL("https://users.metropolia.fi/~jarkkov/temploki.csv");
        } catch (MalformedURLException e) {
            System.err.println(e);
            return;
        }

        try {
            // open the connection and get the input stream
            InputStream istream = myUrl.openStream();

            // jump to character streams
            InputStreamReader istreamreader = new InputStreamReader(istream);

            // and to buffered reader for efficiency
            BufferedReader reader = new BufferedReader(istreamreader);

            String line;
            double sum = 0;
            int count = 0;

            // read line by line + calculate average temperature
            while ((line = reader.readLine()) != null) {
                String[] cols = line.split(";"); // use ; for split every information

                // take information from 01.01.2023
                if (cols.length > 2 && cols[0].contains("01.01.2023")) {
                    try {
                        //  UlkoTalo temperature column, remove "", and replace , to .
                        String tempStr = cols[2].replace("\"", "").replace(",", ".");
                        sum += Double.parseDouble(tempStr);
                        count++;
                    } catch (NumberFormatException e) {
                    }
                }
            }

            // print
            reader.close();
            if (count > 0) {
                System.out.println("Average temperature on 01.01.2023: " + (sum / count) + " C");
            }

        } catch (IOException e) {
            System.err.println(e);
        }
    }
}