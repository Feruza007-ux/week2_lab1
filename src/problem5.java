import java.util.Scanner;

public class problem5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the n ");
        int n = input.nextInt();
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            sum += i*i;

        }
        System.out.println(sum);
    }
}
