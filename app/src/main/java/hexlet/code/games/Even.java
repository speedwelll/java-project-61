package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Even {
    public static void gameEven(Scanner scan) {
        final int MAX_NUMBER = 100;
        String rules = "Answer 'yes' if the number is even, otherwise answer 'no'.";
        String[] answers = new String[Engine.ROUNDS_COUNT];
        String[] questions = new String[Engine.ROUNDS_COUNT];
        for (var i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int randomNumber = ThreadLocalRandom.current().nextInt(0, MAX_NUMBER + 1);
            questions[i] = String.valueOf(randomNumber);
            if (randomNumber % 2 == 0) {
                answers[i] = "yes";
            } else {
                answers[i] = "no";
            }
        }
        Engine.runGame(scan, rules, questions, answers);
    }
}
