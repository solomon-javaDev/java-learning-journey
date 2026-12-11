package solomon;
import java.util.Scanner;
/*
I'm using this class to test for scanner input
1. Look at the import statement
*/
public class ScannerTesting {

    public static void main(String[] args) {
       
        /*
        The aim is to get two numbers from the user, and perform an arithmetic operation
        I'll store the values from the user in two separate variables
        */

        System.out.println("Input two numbers please: .....");

        Scanner scanner = new Scanner(System.in);

        System.out.println("First number please: ");
        int num1 = scanner.nextInt()  ;  // the first value from the user

        System.out.println("Second number please: ");
        int num2 = scanner.nextInt(); //the second value from the user

        int sum = num1 + num2; 

      

        scanner.close();

        System.out.println("The sum is " + sum);
    }
}
