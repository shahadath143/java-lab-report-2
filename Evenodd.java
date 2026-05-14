public class Evenodd {
    public static void main(String[] args) {

        // Array declaration
        int[] arr = {10, 25, 7, 89, 45, 12, 6};

        int even = 0, odd = 0;

        // Loop through array
        for (int i = 0; i < arr.length; i++) {

            // Check even or odd
            if (arr[i] % 2 == 0)
                even++;
            else
                odd++;
        }

        // Print results
        System.out.println("Even = " + even);
        System.out.println("Odd = " + odd);
    }
}