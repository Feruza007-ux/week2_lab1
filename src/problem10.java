import java.util.Scanner;

public class problem10 {
    public static void main(String[] args) {
        int heads = 0;
        int tails = 0;
        for (int i = 1; i <= 100; i++) {
            int toss = (int)(Math.random()*3);
            if(toss==0){
                heads++;
            }
            else{
                tails++;
            }


        }
        System.out.println("Heads: "+heads);
        System.out.println("Tails: "+tails);
    }
}
