package Week01Java;

import java.nio.channels.SelectableChannel;
import java.util.Scanner;

//Day 1: Calculator

public class Calculator{

        static double input1;
        static double input2;
        static String operation;
        static Scanner scanner = new Scanner(System.in);




    public static void main(String[] args){


        //calculator design
        printCalc();
        selectingNums();
        Calculating(input1, input2, operation);
        
    }

    public static void printCalc(){


        System.out.println("Calculator! " +
        "\n ----------------- " +
        "\n [1]\t[2]\t[3] " +
        "\n [4]\t[5]\t[6] " +
        "\n [7]\t[8]\t[9] " +
        "\n \t[0]\t ");



    }

    public static void selectingNums(){


        System.out.print("Select a number:\t");
        input1 = scanner.nextDouble();

        System.out.print("Select an operation:\t");
        operation = scanner.next();

        System.out.print("Select another number:\t");
        input2 = scanner.nextDouble();
    }

    public static double Calculating(double input1, double input2, String operation){
        double result = 0;
        String again;

        if(operation.equals("+")){
            result = input1 + input2;

            System.out.println("\n\nThe answer I got is " +  result +". Again??");
            System.out.println("....Yes[Y] or No[N]:\t");
            again = scanner.next();

            if(again.equalsIgnoreCase("Y")){
                System.out.println("Ok click run again");

            }

            else if(again.equalsIgnoreCase("N")){
                System.out.println("Okay...");
            }

            else{
                System.out.println("Okay that wasn't an answer bye");
            }
        }

                if(operation.equals("-")){
            result = input1 - input2;

            System.out.println("\n\nThe answer I got is " +  result +". Again??");
            System.out.println("....Yes[Y] or No[N]:\t");
            again = scanner.next();

            if(again.equalsIgnoreCase("Y")){
                System.out.println("Ok click run again");

            }

            else if(again.equalsIgnoreCase("N")){
                System.out.println("Okay...");
            }

            else{
                System.out.println("Okay that wasn't an answer bye");
            }
        }

                if(operation.equals("*")){
            result = input1 * input2;

            System.out.println("\n\nThe answer I got is " +  result +". Again??");
            System.out.println("....Yes[Y] or No[N]:\t");
            again = scanner.next();

            if(again.equalsIgnoreCase("Y")){
                System.out.println("Ok click run again");

            }

            else if(again.equalsIgnoreCase("N")){
                System.out.println("Okay...");
            }

            else{
                System.out.println("Okay that wasn't an answer bye");
            }
        }

                if(operation.equals("/")){
            result = input1 / input2;

            System.out.println("\n\nThe answer I got is " +  result +". Again??");
            System.out.println("....Yes[Y] or No[N]:\t");
            again = scanner.next();

            if(again.equalsIgnoreCase("Y")){
                System.out.println("Ok click run again");

            }

            else if(again.equalsIgnoreCase("N")){
                System.out.println("Okay...");
            }

            else{
                System.out.println("Okay that wasn't an answer bye");
            }
        }

        return result;

    }
}

