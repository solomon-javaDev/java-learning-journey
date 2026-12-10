package solomon;

/*
This class is going to be used to discuss Primitive types in Java
It will also be used to discuss comments in Java
*/
public class PrimitiveTypes {
    //This is a single line comment
    /*
    *This is a multi line comment 
    *There are about 8 primitive types in Java
    that is: 
    1. byte (between -128 to 127)
    2. short (between -32,768 to 32,767)
    3. int (between -2,147,483,648 to 2,147,483,647)
    4. long (between -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807)
    5. float (single precision floating point)
    6. double (double precision floating point)
    7. char (single Unicode character)
    8. boolean (true or false)

    "String" is not a primitive type, but it behaves like one sometimes.
    */

    //What are declarations?


    public static void main(String[] args){

        int x = 11;
        long y = 10000;
        double z = 10.6;
        
        // int numberOfStudents = 42;
        
        //The operators are: +, -, *, /, %
        int remainder = x % 2;

        int sum = 1 + 2 + 3;

        System.out.println(sum);
    }
}
