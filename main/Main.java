package main;

import java.util.Random;

public class Main {
    public static int getRandomNumber(){
        //Generates random numbers
        Random random = new Random(); // creates an instane of random

        //min and max values
        int min = 1;
        int max = 100;

        //makes 0 inclusive and 100 exclusive
        int randNumber = random.nextInt((max - min) + 1) + min;

        return randNumber;
    }

    public static void main(String[] args) throws Exception {
        //Generates and prints the number
        System.out.println("Random Number: " + getRandomNumber());
    }
}
