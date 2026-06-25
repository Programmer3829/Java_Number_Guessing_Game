package main;

import java.util.Random;

public class Main {
    public static int getRandomNumber(){
        Random random = new Random();

        int min = 1;
        int max = 100;

        int randNumber = random.nextInt((max - min) + 1) + min;

        return randNumber;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Random Number: " + getRandomNumber());
    }
}
