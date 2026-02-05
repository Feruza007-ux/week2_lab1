public class problem2 {
    public static void main(String[] args){
        int r = (int)(Math.random()*10)+1;
        double circumference = 2 * r * 3.14;
        double area = 3.14 * r * r;
        System.out.printf("Radius: %d, Circumference: %.2f, Area: %.2f%n", r , circumference, area);



    }
}
