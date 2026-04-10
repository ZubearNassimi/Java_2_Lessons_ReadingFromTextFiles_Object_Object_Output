/**
 * @author Zubear Nassimi
 */
package ReadingFromTextFiles.Object;
import java.util.*;
import java.io.*;

public class Object_Output 
{
    public static void main(String[] args) throws IOException
    {
        File                metaData = new File("cars.bin"); //calling it cars.bin, because saving hashmap into binary file
        FileOutputStream    stream   = new FileOutputStream(metaData);
        ObjectOutputStream  output   = new ObjectOutputStream(stream);
        
        ArrayList<String>   cars     = new ArrayList<>();
        
        cars.add("Range Rover ");
        cars.add("Tesla       ");
        cars.add("BMW         ");
        cars.add("Aston Martin");
        
        output.writeObject(cars);
        
        output.close();
        stream.close();
    }
}
