package Modding;

public class IntegersMath {
    public static void main(String[] args){

        /* INTEGERS & MATH */

        int a = 100;
        int b = 150;

        //addition
        int sum = a + b;
        System.out.println("Sum of addition: " + sum);

        //subtraction
        int sub = a - b;
        System.out.println("Sum of subtraction: " + sub);

        //multiplication
        int multi = a * b;
        System.out.println("Sum of multiplication: " + multi);

        //division
        int div = a / b;
        System.out.println("Sum of division: " + div);

        // Remainder (modulo)
        int remainder = 100 % 2;
        System.out.println("Remaining from 100 / 2: " + remainder);
        // above this is the code which will tell us if the number is even or odd!
        // if the modulo is 0 then it is even, however if the modulo is 1 then its an odd number!

        // 2 examples of odd numbers and even numbers below this, to show how the modulo works with different numbers
        remainder = 100 % 3;
        System.out.println("Remaining from 100 / 3: " + remainder);

        remainder = 100 % 4;
        System.out.println("Remaining from 100 / 4: " + remainder);

        // below this is the code which will tell us if the number is even or odd!
        // the if statment checks if the remainder is equal to 0,
        // if so it will print EVEN!
        if (remainder == 0) {
            System.out.println("EVEN");
        }

        // Now just underneath the previous if statement we also have this else statement.
        // This will check if the remainder is equal to 1,
        // if so it will print ODD!
        else {
            System.out.println("ODD");
        }
        // Ofcourse this wont exactly work as the code is currently setup
        // this is due to the fact that the code is read from top to bottom and the very last remainder is 0
        // so the if statement will always be true and print EVEN!
        // to me this it seems like its best to keep it to just ONE remainder at the time,
        // so that the if and else statements can work properly and not just print EVEN every time.


        // SOME MATH METHODS
        System.out.println("Absolute value of -100: " + Math.abs(-100)); // absolute value of a number

        System.out.println("Ceiling: " + Math.ceil(1.125)); // rounds a number up
        System.out.println("Round: " + Math.round(1.125)); // rounds a number to the nearest full number
        System.out.println("Floor: " + Math.floor(1.125)); // rounds a number down

        System.out.println("Minimum: " + Math.min(10,100)); // returns the minimum of two numbers
        System.out.println("Maximum: " + Math.max(20,200)); // returns the maximum of two numbers



    }

}
