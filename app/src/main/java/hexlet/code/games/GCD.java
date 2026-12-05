package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class GCD {
    public static void gameGCD(Scanner scan) {
        final int MAX_NUMBER = 100;
        final int MAX_DIVISOR = 20;
        String rules = "Find the greatest common divisor of given numbers.";
        String[] answers = new String[Engine.ROUNDS_COUNT];
        String[] questions = new String[Engine.ROUNDS_COUNT];
        for (var i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int divisor = ThreadLocalRandom.current().nextInt(1, MAX_DIVISOR + 1);
            int maxMultiplier = MAX_NUMBER / divisor;
            int randomNumber1 = ThreadLocalRandom.current().nextInt(2, maxMultiplier + 1) * divisor;
            int randomNumber2 = ThreadLocalRandom.current().nextInt(2, maxMultiplier + 1) * divisor;
            int temp = 0;
            questions[i] = randomNumber1 + " " + randomNumber2;
            while (randomNumber2 > 0) {
                temp = randomNumber1 % randomNumber2;
                randomNumber1 = randomNumber2;
                randomNumber2 = temp;
            }
            answers[i] = randomNumber1 + "";
        }
        Engine.runGame(scan, rules, questions, answers);
    }
}
