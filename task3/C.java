
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int X = input.nextInt();
        double Y = input.nextDouble();

        if (X % 5 == 0 && Y >= X + 0.50) {
            Y = Y - X - 0.50;
        }

        System.out.printf("%.2f", Y);
    }
}
