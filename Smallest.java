public class Smallest {
    public static void main(String[] args) {

        // Array declaration
        int[] arr = {10, 25, 7, 89, 45};

        // Assume first element is maximum
        int min = arr[0];

for(int i = 1; i < arr.length; i++) {
    if(arr[i] < min) {
        min = arr[i];
    }
}

System.out.println(min);
        

        // Print maximum value
        System.out.println("Maximum number is: " + min);
    }
}