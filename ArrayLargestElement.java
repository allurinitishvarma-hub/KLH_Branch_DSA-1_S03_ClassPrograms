import java.util.Scanner;
public class ArrayLargestElement
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " values:");
        for (int i = 0; i < n; i++)
        {
            numbers[i] = sc.nextInt();
        }

        // Find the largest element
        int largest = numbers[0];
        for (int i = 1; i < n; i++)
        {
            if (numbers[i] > largest)
            {
                largest = numbers[i];
            }
        }

        System.out.println("The largest element in the array is: " + largest);
    }
}