package  com.pluralsight;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        // Setting up my Scanner variable
        Scanner console = new Scanner(System.in);

        // Declaring what variables I want the user to define and setting them to zero for now
        double num1 = 0; double num2 = 0;

        // Here I ask the user for the first number
        System.out.println("Type a number, and then press Enter");
        num1 = Double.parseDouble(console.nextLine());

        // And here the second
        System.out.println("Type another number, and then press Enter");
        num2 = Double.parseDouble(console.nextLine());

        // I know we haven't gone over it yet, but here I'll prompt the user for switch case options for more functionality
        System.out.println("Choose an option from the following list:");
        System.out.println("\ta - Add");
        System.out.println("\ts - Subtract");
        System.out.println("\tm - Multiply");
        System.out.println("\td - Divide");
        System.out.print("Your option? ");

        // Here I create the switch case
        switch (console.nextLine()) {
            case "a":
                System.out.println("Your result: " + num1 + " + " + num2 + " = " + (num1 + num2));
                break;
            case "s":
                System.out.println("Your result: " + num1 + " - " + num2 + " = " + (num1 - num2));
                break;
            case "m":
                System.out.println("Your result: " + num1 + " * " + num2 + " = " + (num1 * num2));
                break;
            case "d":
                System.out.println("Your result: " + num1 + " / " + num2 + " = " + (num1 / num2));
                break;
        }

        // After learning about the buffering of streams, I decided to add this last bit just to familiarize myself with the idea of clearing the streams like this
        System.out.print("Press any key to close the Calculator console app...");
        console.nextLine();
    }
}