import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int temp = Math.abs(num);
        int count = 0;

        do {
            temp /= 10;
            count++;
        } while (temp != 0);

        System.out.println("Number of digits: " + count);
        sc.close();
    }
}
