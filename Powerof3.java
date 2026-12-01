import java.util.Scanner;
public class Powerof3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int powerOf3 = 1;
        for (int i = 1; i <= n; i++) {
            powerOf3 = powerOf3 * 3;
        }
        System.out.println("3 raised to the power of " + n + " is: " + powerOf3);
    }
    
}
