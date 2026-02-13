
import java.util.Scanner;


public class Calculate {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p;
        int s;
        double d;
        System.out.print("Enter length:");
        int a = input.nextInt();
        p = a*4;
        s = a*a;
        d = a*Math.sqrt(2);

        System.out.println("Perimeter " + p);
        System.out.println("Area " + s);
        System.out.println("Diagonal " + d);
    }
    
}