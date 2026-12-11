package solomon.conditionals;

import java.util.Scanner;

public class MyIfStatements {
    public static void main(String[] args) {
        /*
        *I want the user to put in one of the characters (+,-,/,*,%)
        *1. Get the user's choice of operation
        *2. Get the two numbers
        *3. Perform the operation
        *4. If the enters an invalid character, return an error message

        if (condition){
         <code to perform when the condition is true>
        }else{
            <code to perform when the condition is false>
            }

        */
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
        }else{
            System.out.println("The choice is not add");
        }

        if(userChoice.matches("sub")){

             System.out.println("First number please: ");
            int num1 = scanner.nextInt()  ;  // the first value from the user

              System.out.println("Second number please: ");
            int num2 = scanner.nextInt(); //the second value from the user

          int sub = num1 - num2; 

            System.out.println("The subtraction is " + sub);
        }else{
            System.out.println("The choice is not sub");
        }

        if(userChoice.matches("mup")){

             System.out.println("First number please: ");
            int num1 = scanner.nextInt()  ;  // the first value from the user

              System.out.println("Second number please: ");
            int num2 = scanner.nextInt(); //the second value from the user

          int mup = num1 * num2; 

            System.out.println("The multiplication is " + mup);
        }else{
            System.out.println("The choice is not mup");
        }

        if(userChoice.matches("div")){

             System.out.println("First number please: ");
            int num1 = scanner.nextInt()  ;  // the first value from the user

              System.out.println("Second number please: ");
            int num2 = scanner.nextInt(); //the second value from the user

          int div = num1 / num2; 

            System.out.println("The division is " + div);
        } else{
            System.out.println("the choice is not div");
        }




        scanner.close();

       
    }
}
