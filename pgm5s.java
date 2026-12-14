
import java.net.*;

public class UDPServer {

    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(5000);

        byte[] buffer = new byte[1024];

        System.out.println("Server is waiting...");

        while(true) {

            DatagramPacket dp = new DatagramPacket(buffer, buffer.length);

            ds.receive(dp);

            String message = new String(dp.getData(), 0, dp.getLength());

            System.out.println("Received from client: " + message);
        }
    }
}
