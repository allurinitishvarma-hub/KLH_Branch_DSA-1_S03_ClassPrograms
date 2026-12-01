import java.util.Scanner;
class ArrayElementsReverse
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
        
        System.out.println("The elements of the array are:");
        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        System.out.println("Array elements in reverse order:");
        for (int i = n - 1; i >= 0; i--)
        {
            System.out.print(numbers[i] + " ");
        }
    }
}