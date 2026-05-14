import java.util.Scanner;

public class Iiuctv {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int X = sc.nextInt();

        int subscriptions = (N + 5) / 6;
        int totalCost = subscriptions * X;

        System.out.println(totalCost);
    }
}