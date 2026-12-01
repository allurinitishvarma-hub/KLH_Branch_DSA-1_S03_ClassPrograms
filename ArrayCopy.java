//Write a java program to copy one array elements into another
import java.util.Scanner;
public class ArrayCopy {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input size of the array
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Create the original array
        int[] originalArray = new int[size];

        // Input elements into the original array
        System.out.println("Enter " + size + " elements for the original array:");
        for (int i = 0; i < size; i++) {
            originalArray[i] = scanner.nextInt();
        }

        // Create a new array to copy elements into
        int[] copiedArray = new int[size];

        // Copy elements from original array to copied array
        for (int i = 0; i < size; i++) {
            copiedArray[i] = originalArray[i];
        }

        // Display the copied array
        System.out.println("Copied array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print(copiedArray[i] + " ");
        }
    }
}