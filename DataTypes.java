
import java.util.Scanner;

public class DataTypes {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Integer a = ");
        int a = sc.nextInt();
        System.out.println("Enter double b = ");
        double b = sc.nextDouble();
        System.out.println("Enter Character c = ");
        char c = sc.next().charAt(0);
        System.out.println("Enter String d = ");
        String d = sc.next();

        sc.close();

        System.out.println("Values are");

        System.out.println("Integer  = " + a);
        System.out.println("Double  = " + b);
        System.out.println("Character  = " + c);
        System.out.println("String  = " + d);

    }

}
