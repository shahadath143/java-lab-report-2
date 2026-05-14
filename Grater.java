import java.util.Scanner;

public class Grater {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        double avg = (A + B) / 2.0;

        if(avg > C)
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}