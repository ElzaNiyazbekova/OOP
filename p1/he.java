
import java.util.Scanner;

// public class he {
//     public static void main(String[] args) {
//         System.out.println("Hello, World!");
//     }
// }

public class Calculate {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p;
        int s;
        double d;
        System.out.print("Enter length:");
        int a = input.nextInt();
        p = a*4;
        s = a^2;
        d = a*Math.sqrt(2);

        System.out.printf("Perimeter", p);
        System.out.printf("Area", s);
        System.out.printf("Diagonal", d);
    }
    
}