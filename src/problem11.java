import java.util.Scanner;

public class problem11 {
    public static void main(String[] args) {
        int num = (int)(Math.random()*50)+1;
        Scanner input = new Scanner(System.in);

        for (int i = 0; i <= 5; i++) {
            System.out.println("Enter your guess: ");
            int guess = input.nextInt();
            if(guess>num){
                System.out.println("Too high");
            }
            else if(guess<num){
                System.out.println("Too Low");
            }
            else if(guess==num){
                System.out.println("You got it!!!");
            }
            else if(i==5){
                System.out.println("You lost");
                break;
            }


        }
    }
}
