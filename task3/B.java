
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int k = input.nextInt();

        int[] r = new int[2 * n + 1];

        for (int i = 0; i < r.length; i++) {
            r[i] = input.nextInt();
        }

        for (int i = 1; i < 2 * n; i += 2) {
            if (k > 0 && r[i] - 1 > r[i - 1]
                    && r[i] - 1 > r[i + 1]) {

                r[i]--;
                k--;
            }
        }

        for (int i = 0; i < r.length; i++) {
            System.out.print(r[i] + " ");
        }
    }
}
