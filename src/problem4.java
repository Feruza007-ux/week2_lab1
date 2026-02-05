import java.util.Scanner;

public class problem4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your weight: ");
        double weight = input.nextDouble();
        input = new Scanner(System.in);
        System.out.println("Enter your height: ");
        double height = input.nextDouble();
        double BMI = (weight/(height * height));
        if (BMI < 18.5){
            System.out.println("Underweight" + BMI);
        }
        else if(BMI>18.5 && BMI < 24.9){
            System.out.println("Normal weight" + BMI);
        }
        else if(BMI>25 && BMI < 29.9){
            System.out.println("Overweight" + BMI);
        }
        else{
            System.out.println("Obese");
        }
    }
}
