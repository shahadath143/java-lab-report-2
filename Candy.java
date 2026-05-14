import java.util.Scanner;

public class Candy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int X = sc.nextInt();

        int remaining = N - X;

        int packets = (remaining + 3) / 4;

        System.out.println(packets);
    }
}