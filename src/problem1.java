import java.util.Scanner;

public class problem1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the numbers (0 to stop): ");
        int sum = 0;
        int num;
        while(true){
            num = input.nextInt();
            if(num==0){
                break;
            }
            else {
                sum += num;
            }


        }
        System.out.println(sum);

    }
}
