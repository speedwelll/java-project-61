package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Prime {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }
        var i = 3;
        while (i < number) {
            if (number % i == 0) {
                return false;
            }
            i += 2;
        }
        return true;
    }

    public static void gamePrime(Scanner scan) {
        final int MAX_NUMBER = 100;
        String rules = "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
        String[] answers = new String[Engine.ROUNDS_COUNT];
        String[] questions = new String[Engine.ROUNDS_COUNT];
        for (var i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int randomNumber = ThreadLocalRandom.current().nextInt(0, MAX_NUMBER + 1);
            questions[i] = randomNumber + "";
            answers[i] = isPrime(randomNumber) ? "yes" : "no";
        }
        Engine.runGame(scan, rules, questions, answers);
    }
}
