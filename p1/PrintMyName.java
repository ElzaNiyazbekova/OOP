import java.util.Scanner;

// public class he {
//     public static void main(String[] args) {
//         System.out.println("Hello, World!");
//     }
// }

public class PrintMyName {
    public static void main(String[] args) {
        Scanner input = new Scanner( System.in);
        
        System.out.print("Enter your name:");
        String s = input.nextLine();
        System.out.println("+---+");
        System.out.println("|"+s+"|");
        System.out.println("+---+");
        
    }
    
}