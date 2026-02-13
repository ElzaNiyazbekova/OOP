import java.util.Scanner;


public class prob5 {

    public static void main(String[] args) {

        Scanner input = new Scanner( System.in);
        double b = input.nextDouble();
        double  p= 12.0;

        double m = b * p / 100;
        double m2 = b + m;

        System.out.println("+" + m2);
    }
}