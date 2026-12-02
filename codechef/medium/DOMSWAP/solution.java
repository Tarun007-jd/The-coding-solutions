
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int N = sc.nextInt();
            int X = sc.nextInt();
            int Y = sc.nextInt();

            int A[] = new int[N + 1];
            int B[] = new int[N + 1];

            for (int i = 1; i <= N; i++) {
                A[i] = sc.nextInt();
            }

            for (int i = 1; i <= N; i++) {
                B[i] = sc.nextInt();
            }

            int low = Math.min(B[X], B[Y]);
            int high = Math.max(B[X], B[Y]);

            long sum = 0;

            for (int i = 1; i <= N; i++) {
                if (B[i] > low && B[i] < high) {
                    sum += A[i];
                }
            }

            long ans = (long) A[X] * A[Y]
                     + sum * (A[X] + A[Y]);

            System.out.println(ans);
        }

        sc.close();
    }
}
