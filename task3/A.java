
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int H = input.nextInt();
        int A = input.nextInt();

        int answer = (int) Math.ceil((double) H / A);

        System.out.println(answer);
    }
}
