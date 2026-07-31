package Week01Java;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NumGuessingGame {
    static Scanner scanner = new Scanner(System.in);
    static int tries = 1;

    public static void main(String[] args) {
        int random = (int)(Math.random() * 11);
        String gamemode;

        System.out.println("Secret number: " + random);

        System.out.println("Guessing Game!!");
        System.out.println("------------------------");
        System.out.println("Select a game mode:");
        System.out.println("Easy\tMedium\tHard");
        System.out.print("Gamemode:\t");
        
        gamemode = scanner.next();
        System.out.println("Okay, I'm thinking of a number...guess it:\t");
        ValidGuessing(gamemode, random);
        

    }

    public static int ValidGuessing(String gamemode, int random){
        int guess;

        try{
             guess = scanner.nextInt();
        }catch(InputMismatchException e){
            System.out.println("Hey, that wasn't a number...try again:\t");

            scanner.nextLine();

            guess = ValidGuessing(gamemode, random);
        }

        if(tries == 1){
            SelectGamemode(guess, gamemode, random);
        }

        return guess;


        

    }

    public static void SelectGamemode(int guess, String gamemode, int random){
        if(gamemode.equalsIgnoreCase("Easy")){
            EasyGuessing(guess, random);
        }

        else if(gamemode.equalsIgnoreCase("Medium") || gamemode.equalsIgnoreCase("Med") ){
            MedGuessing(guess, random);
        }

        else if(gamemode.equalsIgnoreCase("Hard")){
            HardGuessing(guess, random);
        }

        else{
            System.out.println("That wasn't a option...bye");
        }
    }

    public static void EasyGuessing(int guess, int random){
         

        while(!(guess == random)){
            System.out.println("\nUm...no, that's not it");

            if(guess > random){
                System.out.println("I think the number is lower!");
            }

            else{
                System.out.println("I think the number is higher!");
            }

            System.out.println("Try again!:\t");
            tries++;

            guess = ValidGuessing("easy", random);
        }

        if(guess == random){
            System.out.println("\nYou got it!! Good job");
            System.out.println("Wow, it took you " + tries + " tries!");
        }

    }

    
    public static void MedGuessing(int guess, int random){

        while(!(guess == random) && tries < 5){
            System.out.println("\nUm...no, that's not it.");

            if(guess > random){
                System.out.println("I think the number is lower!");
            }

            else{
                System.out.println("I think the number is higher!");
            }


            System.out.println("Try again! ("+ tries + "/5):\t");
            tries++;

            guess = ValidGuessing("medium", random);
        }

        if(guess == random){
            System.out.println("\nYou got it!! Good job");
        }
        else{
            System.out.println("You ran out of tries!! :(");
            System.out.println("The number was: " + random);
        }

    }

        public static void HardGuessing(int guess, int random){

        while(!(guess == random) && tries < 3){
            System.out.println("\nUm...no, that's not it");
            System.out.println("Try again! ("+ tries + "/3):\t");

            tries++;
            guess = ValidGuessing("hard", random);
        }

        if(guess == random){
            System.out.println("\nYou got it!! Good job");
        }
        else{
            System.out.println("You ran out of tries!! :(");
            System.out.println("The number was: " + random);
        }


    }
    
}
