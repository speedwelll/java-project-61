package hexlet.code;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Even {
    public static void gameEven(Scanner scan) {
        final int ROUNDS_COUNT = 3;
        final int MAX_NUMBER = 100;
        System.out.println("Welcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String name = scan.next();
        System.out.println("Hello, " + name + "!");
        System.out.println("Answer 'yes' if the number is even, otherwise answer 'no'.");
        for (var i = 0; i < ROUNDS_COUNT; i++) {
            int randomNumber = ThreadLocalRandom.current().nextInt(0, MAX_NUMBER + 1);
            System.out.println("Question: " + randomNumber);
            System.out.print("Your answer: ");
            String answer = scan.next();
            String correctAnswer;
            if (randomNumber % 2 == 0) {
                correctAnswer = "yes";
            } else {
                correctAnswer = "no";
            }
            if (correctAnswer.equals(answer)) {
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong!");
                return;
            }
        }
        System.out.println("Congratulations, " + name + "!");
    }
}
