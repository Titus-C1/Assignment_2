package AssignmentTwo;

import java.io.*;

public class Five {

    static void readFile() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter text:");
        String str = br.readLine();
        System.out.println("You entered: " + str);
    }

    public static void main(String[] args) throws IOException {
        readFile();
    }
}