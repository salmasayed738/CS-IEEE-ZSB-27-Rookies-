
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int N = input.nextInt();
        int K = input.nextInt();

        int count = 0;

        while (N > 0) {
            N = N / K;
            count++;
        }

        System.out.println(count);
    }
}
