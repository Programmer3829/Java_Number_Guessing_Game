package main;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static int getRandomNumber(){
        //More simple random number generator
        Random rand = new Random();
        return rand.nextInt(100) + 1;
    }

    public static String giveHint(int number, int guess){
        //If statements/logic for guesses
        if (number == guess){
            return "You guessed it right!!";
        }

        if (guess >= (number - 10) && guess <= (number + 10)){
            return "Hot";
        } else {
            return "Cold";
        }
    }

    public static void runGuess(){
        //Make the random number secret (no output) and informs the user
        //if their answer is right.
        int secretNumber = getRandomNumber();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number between 1 and 100: ");
        int userGuess = scanner.nextInt();

        String hint = giveHint(secretNumber, userGuess);
        if(hint.equals("Right")){
            System.out.println("You guessed the number right!!");
        } else {
            System.out.println(hint);
        }

        scanner.close();
    }

    public static void main(String[] args) throws Exception {
        runGuess();
    }
}
