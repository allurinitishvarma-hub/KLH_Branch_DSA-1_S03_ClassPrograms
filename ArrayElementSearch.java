import java.util.Scanner;
public class ArrayElementSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " values:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int searchElement = sc.nextInt();

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (numbers[i] == searchElement) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(searchElement + " is present in the array.");
        } else {
            System.out.println(searchElement + " is not present in the array.");
        }
    }
}
