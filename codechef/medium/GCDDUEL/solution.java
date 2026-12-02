
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int N = sc.nextInt();
            int K = sc.nextInt();

            int A[] = new int[N];

            for (int i = 0; i < N; i++) {
                A[i] = sc.nextInt();
            }

            int moves = 0;
            boolean firstMove = false;

            for (int i = 0; i < N; i++) {

                boolean isolated = true;
                long lcm = 1;

                for (int j = 0; j < N; j++) {

                    if (i == j) {
                        continue;
                    }

                    // Check whether A[i] is coprime
                    if (gcd(A[i], A[j]) != 1) {
                        isolated = false;
                    }

                    // Calculate LCM of all other elements
                    if (lcm <= K) {
                        lcm = (lcm / gcd((int) lcm, A[j])) * A[j];

                        if (lcm > K) {
                            lcm = K + 1L;
                        }
                    }
                }

                if (isolated && A[i] > 1) {

                    moves++;

                    if (lcm <= K) {
                        firstMove = true;
                    }
                }
            }

            if (firstMove && moves % 2 == 1) {
                System.out.println("Alice");
            } else {
                System.out.println("Bob");
            }
        }

        sc.close();
    }
}
