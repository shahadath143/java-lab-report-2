public class Average {
    public static void main(String[] args) {

        // Array declaration
        int[] arr = {10, 25, 7, 89, 45};

        int sum = 0;

        // Loop to calculate sum
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        // Calculate average
        double avg = (double) sum / arr.length;

        // Print result
        System.out.println("Average = " + avg);
    }
}