
import java.io.*;
import java.net.*;
import java.util.*;

public class TCPClient {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        Socket s = new Socket("localhost", 5000);

        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos = new DataOutputStream(s.getOutputStream());

        System.out.print("Enter filename: ");
        String filename = sc.nextLine();

        dos.writeUTF(filename);

        String line;

        while(!(line = dis.readUTF()).equals("END")) {
            System.out.println(line);
        }

        s.close();
        sc.close();
    }
}
