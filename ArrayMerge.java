//Write a java program to merge 2 arrays
import java.util.Scanner;
public class ArrayMerge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input size of the first array
        System.out.print("Enter the size of the first array: ");
        int size1 = scanner.nextInt();

        // Create the first array
        int[] array1 = new int[size1];

        // Input elements into the first array
        System.out.println("Enter " + size1 + " elements for the first array:");
        for (int i = 0; i < size1; i++) {
            array1[i] = scanner.nextInt();
        }

        // Input size of the second array
        System.out.print("Enter the size of the second array: ");
        int size2 = scanner.nextInt();

        // Create the second array
        int[] array2 = new int[size2];

        // Input elements into the second array
        System.out.println("Enter " + size2 + " elements for the second array:");
        for (int i = 0; i < size2; i++) {
            array2[i] = scanner.nextInt();
        }

        // Create a new array to hold merged elements
        int[] mergedArray = new int[size1 + size2];

        // Copy elements from the first array to merged array
        for (int i = 0; i < size1; i++) {
            mergedArray[i] = array1[i];
        }

        // Copy elements from the second array to merged array
        for (int i = 0; i < size2; i++) {
            mergedArray[size1 + i] = array2[i];
        }

        // Display the merged array
        System.out.println("Merged array elements:");
        for (int i = 0; i < mergedArray.length; i++) {
            System.out.print(mergedArray[i] + " ");
        }
    }
}
