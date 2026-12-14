
import java.net.*;
import java.util.*;

public class UDPClient {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        DatagramSocket ds = new DatagramSocket();

        InetAddress ip = InetAddress.getByName("localhost");

        while(true) {

            System.out.print("Enter message: ");
            String message = sc.nextLine();

            if(message.equalsIgnoreCase("exit"))
                break;

            byte[] data = message.getBytes();

            DatagramPacket dp = new DatagramPacket(data, data.length, ip, 5000);

            ds.send(dp);
        }

        ds.close();
        sc.close();
    }
}
