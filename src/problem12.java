import java.util.Scanner;

public class problem12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the year:  ");
        int year = input.nextInt();
        if( year%4==0 && year%100 !=0){
            System.out.println("It is leap  year");
        }
        else{
            System.out.println("It is not the leap year!");
        }
}}
