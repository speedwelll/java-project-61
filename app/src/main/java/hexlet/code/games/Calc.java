package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Calc {
    public static void gameCalc(Scanner scan) {
        final int MAX_NUMBER_FOR_MULTIPLICATION = 11;
        final int FIRST_MAX_NUMBER_FOR_MULTIPLICATION = 20;
        final int MAX_NUMBER = 100;
        String rules = "What is the result of the expression?";
        String[] answers = new String[Engine.ROUNDS_COUNT];
        String[] questions = new String[Engine.ROUNDS_COUNT];
        String[] operations = new String[3];
        operations[0] = "+";
        operations[1] = "-";
        operations[2] = "*";
        for (var i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int randomNumber1;
            int randomNumber2;
            int randomOperation = ThreadLocalRandom.current().nextInt(0, operations.length);
            if (operations[2].equals(operations[randomOperation])) {
                randomNumber1 =
                        ThreadLocalRandom.current()
                                .nextInt(2, FIRST_MAX_NUMBER_FOR_MULTIPLICATION + 1);
                randomNumber2 =
                        ThreadLocalRandom.current().nextInt(2, MAX_NUMBER_FOR_MULTIPLICATION + 1);
            } else {
                randomNumber1 = ThreadLocalRandom.current().nextInt(0, MAX_NUMBER + 1);
                randomNumber2 = ThreadLocalRandom.current().nextInt(0, MAX_NUMBER + 1);
            }
            questions[i] =
                    String.valueOf(randomNumber1)
                            + " "
                            + operations[randomOperation]
                            + " "
                            + String.valueOf(randomNumber2);
            switch (randomOperation) {
                case 0 -> answers[i] = randomNumber1 + randomNumber2 + "";
                case 1 -> answers[i] = randomNumber1 - randomNumber2 + "";
                case 2 -> answers[i] = randomNumber1 * randomNumber2 + "";
            }
        }
        Engine.runGame(scan, rules, questions, answers);
    }
}
