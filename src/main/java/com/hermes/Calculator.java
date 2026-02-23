package com.hermes;

import java.util.Scanner;
import java.util.concurrent.ExecutionException;

public class Calculator
{

    public static double calculate(double number1, double number2, String operation) throws Exception{

       return switch(operation){
            case "/" -> {
                if(number2 == 0 ){
                    throw new ArithmeticException("The denominator shouldn't be null");
                }else{
                    yield number1/number2;
                }
            }
            case "+" -> number1+number2;
            case "-" -> number1-number2;
            case "*" -> number1*number2;
            default -> throw new Exception("Unknown operation");
        };

    }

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

            double result;

            result = calculate(number1, number2, operation);

            System.out.println("The result is " + result);

        }catch (ArithmeticException e){
            System.out.println("Error: " + e.getMessage());
        }catch (Exception e){
            System.out.println("Enter a valid data");
        }
    }
}
