
import java.io.*;
import java.net.*;

public class TCPServer {

    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);

        System.out.println("Server waiting for client...");

        while(true) {

            Socket s = ss.accept();

            DataInputStream dis = new DataInputStream(s.getInputStream());
            DataOutputStream dos = new DataOutputStream(s.getOutputStream());

            String filename = dis.readUTF();

            File file = new File(filename);

            if(file.exists()) {

                BufferedReader br = new BufferedReader(new FileReader(file));

                String line;

                while((line = br.readLine()) != null) {
                    dos.writeUTF(line);
                }

                br.close();
                dos.writeUTF("END");
            }
            else {
                dos.writeUTF("File not found.");
                dos.writeUTF("END");
            }

            s.close();
        }
    }
}
