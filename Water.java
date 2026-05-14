import java.util.Scanner;

public class Water {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int B1 = sc.nextInt();
        int B2 = sc.nextInt();
        int B3 = sc.nextInt();

        int empty = 0;

        if (B1 == 0) empty++;
        if (B2 == 0) empty++;
        if (B3 == 0) empty++;

        if (empty >= 2) {
            System.out.println("FILL");
        } else {
            System.out.println("WAIT");
        }
    }
}