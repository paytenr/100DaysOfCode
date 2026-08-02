package Week01Java;
import java.util.Scanner;

public class RockPaperScissors {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        String choice;
        int choiceNum;
        String myChoice;

        System.out.println("Lets play rock paper scissors!");

        myChoice = ComputerChoice();

        System.out.println("Okay, I have my choice. Whats yours?");
        System.out.print("(Rock, Paper or Scissors?): ");

        choice = scanner.next();

        choiceNum = Number(choice);

        
        Deciding(myChoice, choiceNum);
    }

    public static int Number(String choice) {
        System.out.println();

        if (choice.equalsIgnoreCase("rock")) {
            return 0;
        }
        if (choice.equalsIgnoreCase("paper")) {
            return 1;
        }
        if (choice.equalsIgnoreCase("scissors")) {
            return 2;
        }

        return -1;
    }

    public static String ComputerChoice() {
    int random = (int)(Math.random() * 3);

    if (random == 0) {
        return "rock";
    } else if (random == 1) {
        return "paper";
    } else {
        return "scissors";
    }
}

    public static void Deciding(String myChoice, int choiceNum) {

        System.out.println("Okay, my option was: " + myChoice);

        switch (choiceNum) {

            case 0:

                if (myChoice.equalsIgnoreCase("rock")) {
                    System.out.println("Aww, we tied! Let's try again!");
                    String choice = scanner.next();
                    choiceNum = Number(choice);
                    myChoice = ComputerChoice();
                    Deciding(myChoice, choiceNum);
                } 
                else if (myChoice.equalsIgnoreCase("paper")) {
                    System.out.println("Loser lollll");
                } 
                else {
                    System.out.println("Hey, you won!!");
                }
                break;

            case 1:

                if (myChoice.equalsIgnoreCase("rock")) {
                    System.out.println("Hey, you won!!");
                } 
                else if (myChoice.equalsIgnoreCase("paper")) {
                    System.out.println("Ohhh we tied! Let's go again-");
                    myChoice = ComputerChoice();
                    String choice = scanner.next();
                    choiceNum = Number(choice);
                    Deciding(myChoice, choiceNum);
                } 
                else {
                    System.out.println("Loser lollll");
                }
                break;

            case 2:

                if (myChoice.equalsIgnoreCase("rock")) {
                    System.out.println("Loser lollll");
                } 
                else if (myChoice.equalsIgnoreCase("paper")) {
                    System.out.println("Hey, you won!!");
                } 
                else {
                    System.out.println("We tied!!! Again!!!");
                    myChoice = ComputerChoice();
                    String choice = scanner.next();
                    choiceNum = Number(choice);
                    Deciding(myChoice, choiceNum);
                }
                break;

            default:
                System.out.println("Your choice was... okay whatever bro");
                break;
        }



    }
}