public class Largest {
    public static void main(String[] args) {

        // Array declaration
        int[] arr = {10, 25, 7, 89, 45};

        // Assume first element is maximum
        int max = arr[0];

        // Loop through the array
        for (int i = 1; i < arr.length; i++) {

            // Check if current element is greater
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Print maximum value
        System.out.println("Maximum number is: " + max);
    }
}