public class Search {
    public static void main(String[] args) {

        // Array declaration
        int[] arr = {5, 12, 10, 7, 25};

        int key = 10;
        boolean found = false;

        // Loop to search the key
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                found = true;
                break;
            }
        }

        // Result output
        if (found)
            System.out.println("Found");
        else
            System.out.println("Not Found");
    }
}