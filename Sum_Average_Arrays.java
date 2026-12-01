import java.util.Scanner;
class Sum_Average_Array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n, sum = 0;
        double average;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int[] numbers = new int[n];

        // Read array elements
        System.out.println("Enter " + n + " values:");
        for (int i = 0; i < n; i++)
        {
            numbers[i] = sc.nextInt();
            sum = sum + numbers[i];
        }

        // Calculate average
        average = (double) sum / n;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }
}
