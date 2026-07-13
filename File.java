import java.io.*;
public class File {
     public static void main(String[] args) {

        try {
            FileReader fr =
                new FileReader("test.txt");

            fr.close();
        }
        catch(IOException e) {
            System.out.println(
                "Error: " + e.getMessage()
            );
        }
    }
}
