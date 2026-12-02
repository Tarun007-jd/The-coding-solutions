
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            String S = sc.next();

            int count = 0;
            int i = 0;

            while (i < N) {
                int j = i;

                // Find consecutive repeating characters
                while (j < N && S.charAt(i) == S.charAt(j)) {
                    j++;
                }

                int len = j - i;

                // Minimum replacements for this group
                count += len / 3;

                i = j;
            }

            System.out.println(count);
        }

        sc.close();
    }
}
