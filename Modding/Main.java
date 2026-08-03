package Modding;
// just learning the basics of java, will be adding more to this as I go along, this is just a simple program that will print out some variables to the console
public class Main  {   
    public static void main(String[] args) {
        // bellow this is  the variable type of integer, this allows you to store whole numbers in the variable points
        
        int points;         //Declaration
        points = 100;       //Assignment
        int x = -69;        //Declaration and assignment in one line
        
        //bellow this is where we are printing the variable points and x to the console, this will display the values of the variables in the console
        System.out.println(points);
        System.out.println(x);

        //bellow this is the variable type of float and double, this allows you to store decimal numbers in the variable pi and e as in the example below, 
        // the float variable pi is assigned the value of 3.14159265358979323846f and the double variable e is assigned the value of 2.71828182845904523536. 
        // The values of these variables are then printed to the console.
        float pi = 3.14159265358979323846f;
        System.out.println(pi);
        double e = 2.71828182845904523536;
        System.out.println(e);

        //bellow this are booleans, which are used to store true or false values as shown here. 
        // I've also decided to print them out to the console as well, so i can see how they work.
        boolean iscodingfun = true;
        boolean isjavaeasy = false;
        System.out.println(iscodingfun);
        System.out.println(isjavaeasy);

        //bellow this is the variable type of char, which is used to store a single character.
        // I've also decided to print it out to the console as well, so i can see how it works.
        //bellow this is the variable type of String, which is used to store a sequence of characters.
        // I've also decided to print it out to the console as well, so i can see how it works.
        char grade = 'A';
        String name = "John Doe";
        System.out.println(grade);
        System.out.println(name);
    }

}