package Modding;

import java.util.Scanner;

public class InputOutput {
    public static void main(String[] args){

        /* INPUT & OUTPUT */

        /* OUTPUT */

        //outputting Strings and variables
        System.out.println();
        int Life = 42;
        System.out.println(Life);

        System.out.println("your life is " + Life);


        /* INPUT */

        //inputting Strings and variables using the Scanner class, 
        // this allows you to take input from the user and store it in a variable, 
        // which can then be used later in the program by referencing the variable name in a System.out.println() statement.
        Scanner scanner = new Scanner(System.in);
        
        /* INTEGER INPUT */
        int Number = scanner.nextInt();
        System.out.println("your number is " + Number);

        
        scanner.nextLine(); // consume the newline character left by nextInt()
        /* STRING INPUT */
        String input = scanner.nextLine();
        System.out.println("your input is " + input);
    }
    
}
