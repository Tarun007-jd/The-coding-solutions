
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();

            boolean lamps[] = new boolean[N + 1];

            for (int k = 1; k <= N; k++) {

                // Step 1: Toggle all multiples of k
                for (int j = k; j <= N; j += k) {
                    lamps[j] = !lamps[j];
                }

                // Step 2: If lamp k is ON, toggle lamp k+1
                if (lamps[k] && k + 1 <= N) {
                    lamps[k + 1] = !lamps[k + 1];
                }
            }

            // Count ON lamps
            int count = 0;

            for (int i = 1; i <= N; i++) {
                if (lamps[i]) {
                    count++;
                }
            }

            System.out.println(count);
        }

        sc.close();
    }
}
