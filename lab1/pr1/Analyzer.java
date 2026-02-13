
import java.util.Scanner;

public class Analyzer{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Data data = new Data();
        while(true){
            System.out.println("Enter number (Q to quit): ");
            if(scanner.hasNextInt()){
                int val = scanner.nextInt();
                data.insert(val);
            }else{
                String s = scanner.next();
                if(s.equalsIgnoreCase("Q")) break;
            }
        }
        System.out.println("Average = " + data.getavg());
        System.out.println("Maximum = " + data.getmax());
    }
}