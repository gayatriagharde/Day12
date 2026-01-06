import java.util.Scanner;

public class findBySmallandLargest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter number of elements in the array: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                return;
            }
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Array size must be greater than 0.");
                return;
            }

            int[] arr = new int[n];

            // Input array elements
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Please enter integers only.");
                    return;
                }
                arr[i] = sc.nextInt();
            }

            // Initialize min and max with first element
            int min = arr[0];
            int max = arr[0];

            // Find min and max
            for (int i = 1; i < n; i++) {
                if (arr[i] < min) {
                    min = arr[i];
                }
                if (arr[i] > max) {
                    max = arr[i];
                }
            }

            // Output results
            System.out.println("Smallest element: " + min);
            System.out.println("Largest element: " + max);

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
