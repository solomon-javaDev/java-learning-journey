package solomon.conditionals;

import java.util.Scanner;

public class IfElseStatements {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input two numbers please: .....");
        System.out.println("Please make your choice: +, -, *, /, rem");   
        
        String userChoice = scanner.next();

        if(userChoice.matches("add")){

             System.out.println("First number please: ");
            int num1 = scanner.nextInt()  ;  // the first value from the user

              System.out.println("Second number please: ");
            int num2 = scanner.nextInt(); //the second value from the user

          int sum = num1 + num2; 

            System.out.println("The sum is " + sum);
        } else if (userChoice.matches("sub")) {
             System.out.println("First number please: ");
            int num1 = scanner.nextInt()  ;  // the first value from the user

              System.out.println("Second number please: ");
            int num2 = scanner.nextInt(); //the second value from the user

          int sub = num1 - num2; 

            System.out.println("The subtraction is " + sub);
        } else if(userChoice.matches("mup")){
             System.out.println("First number please: ");
            int num1 = scanner.nextInt()  ;  // the first value from the user

              System.out.println("Second number please: ");
            int num2 = scanner.nextInt(); //the second value from the user

          int mup = num1 * num2; 

            System.out.println("The multiplication is " + mup);
        } else if(userChoice.matches("div")){
             System.out.println("First number please: ");
            int num1 = scanner.nextInt()  ;  // the first value from the user

              System.out.println("Second number please: ");
            int num2 = scanner.nextInt(); //the second value from the user

          int div = num1 / num2; 

            System.out.println("The division is " + div);
        } else {
            System.out.println("The user choice is not among the system's options");
        }

        scanner.close();
    }
}
