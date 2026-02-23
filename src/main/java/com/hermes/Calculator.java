package com.hermes;

import java.util.Scanner;
import java.util.concurrent.ExecutionException;

public class Calculator
{
    public static void main( String[] args )
    {
        try(Scanner scanner = new Scanner(System.in)){

        System.out.println("""   


            Welcome in my calculator program.
        """);
        System.out.print("Enter the first number: ");
        double number1 = scanner.nextDouble();
        System.out.print("Enter the second number: ");
        double number2 = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Which operation do you want to do ? (+, -, *, /): ");

        String operation = scanner.nextLine();

        if(operation.equals("/")){
            if(number2 == 0 ){
                System.out.print("Error, the denominator shouldn't be null");
            }
            else{
                System.out.print("The result is " + (number1/number2));
            }
        }else if(operation.equals("+")){
            System.out.print("The result is " + (number1+number2));
        }else if(operation.equals("-")){
            System.out.print("The result is " + (number1-number2));
        }else if(operation.equals("*")){
            System.out.print("The result is " + (number1*number2));
        }else{
            System.out.print("Unknown operation");
        }

        }catch (Execution e){
            System.out.println("Enter a valid number");
        }
    }
}
