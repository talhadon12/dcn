
import java.util.*;

public class CRC {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter data bits: ");
        String data = sc.next();

        System.out.print("Enter generator bits: ");
        String gen = sc.next();

        int r = gen.length() - 1;

        String dividend = data + "0".repeat(r);
        char[] bits = dividend.toCharArray();

        for(int i = 0; i <= bits.length - gen.length(); i++) {

            if(bits[i] == '1') {

                for(int j = 0; j < gen.length(); j++) {
                    bits[i+j] = (bits[i+j] == gen.charAt(j)) ? '0' : '1';
                }
            }
        }

        String crc = new String(bits, bits.length-r, r);
        String codeword = data + crc;

        System.out.println("CRC Remainder: " + crc);
        System.out.println("Transmitted Codeword: " + codeword);

        bits = codeword.toCharArray();

        for(int i = 0; i <= bits.length - gen.length(); i++) {

            if(bits[i] == '1') {

                for(int j = 0; j < gen.length(); j++) {
                    bits[i+j] = (bits[i+j] == gen.charAt(j)) ? '0' : '1';
                }
            }
        }

        String rem = new String(bits, bits.length-r, r);

        if(rem.equals("0".repeat(r)))
            System.out.println("No error detected.");
        else
            System.out.println("Error detected.");

        sc.close();
    }
}
