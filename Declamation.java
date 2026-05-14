import java.util.Scanner;

public class Declamation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char X = sc.next().charAt(0);

        if (X == 'A' || X == 'B' || X == 'C') {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}