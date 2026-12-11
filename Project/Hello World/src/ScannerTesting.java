import java.util.Scanner;

public class ScannerTesting {
    public static void main(String[] args){
        Scanner sc = new  Scanner (System.in);
        System. out.println ("firstNumber");
        double firstNumber = sc.nextDouble();
        System.out.println ("secondNumber");
        double secondNumber = sc.nextDouble();

        double modulus = firstNumber % secondNumber;
        sc. close();


        System.out.println ("This is the modulus:" + modulus);
    }
}

