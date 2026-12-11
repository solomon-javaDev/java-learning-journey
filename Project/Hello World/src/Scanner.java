public class Scanner {
    public static void main(String[] args){
        java.util.Scanner sc = new java. util. Scanner (System.in);
        System. out.println ("firstNumber");
        double firstNumber = sc.nextDouble();
        System.out.println ("secondNumber");
        double secondNumber = sc.nextDouble();

        double difference = firstNumber - secondNumber;
        sc. close();

        System.out.println ("This is the difference:" + difference);
    }
}

