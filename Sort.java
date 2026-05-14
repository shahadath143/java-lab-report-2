public class Sort {
    public static void main(String[] args) {

        // Array declaration
        int[] arr = {5, 12, 10, 7, 25};

        int key = 10;
        boolean found = false;

        // Searching for the key in array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                found = true;
                break;
            }
        }

        // Printing result
        if (found) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }
    }
}