
import java.util.*;

public class HammingCode {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter data bits: ");
        String data = sc.next();

        int m = data.length();
        int r = 0;

        while(Math.pow(2, r) < m + r + 1) {
            r++;
        }

        int n = m + r;
        int[] code = new int[n+1];

        int j = 0;

        for(int i = 1; i <= n; i++) {

            if((i & (i-1)) != 0) {
                code[i] = data.charAt(j++) - '0';
            }
        }

        for(int p = 1; p <= n; p = p * 2) {

            int parity = 0;

            for(int i = 1; i <= n; i++) {

                if((i & p) != 0) {
                    parity = parity ^ code[i];
                }
            }

            code[p] = parity;
        }

        System.out.print("Transmitted Codeword: ");

        for(int i = 1; i <= n; i++) {
            System.out.print(code[i]);
        }

        System.out.print("\nEnter received codeword: ");
        String received = sc.next();

        if(received.length() != n) {
            System.out.println("Invalid codeword length.");
            sc.close();
            return;
        }

        int error = 0;

        for(int p = 1; p <= n; p = p * 2) {

            int parity = 0;

            for(int i = 1; i <= n; i++) {

                if((i & p) != 0) {
                    parity = parity + received.charAt(i-1) - '0';
                }
            }

            if(parity == 1) {
                error += p;
            }
        }

        if(error == 0) {
            System.out.println("No error detected.");
        }
        else {
            System.out.println("Error detected at position: " + error);
        }

        sc.close();
    }
}
