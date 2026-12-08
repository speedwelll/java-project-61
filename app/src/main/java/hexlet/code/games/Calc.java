package hexlet.code.games;

import hexlet.code.Engine;
import java.util.concurrent.ThreadLocalRandom;

public class Calc {

    public static int calculate(int a, int b, String operation) {
        return switch (operation) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            default -> throw new IllegalArgumentException("Unknown operator");
        };
    }

    public static void gameCalc() {
        final int MAX_NUMBER_FOR_MULTIPLICATION = 11;
        final int FIRST_MAX_NUMBER_FOR_MULTIPLICATION = 20;
        final int MAX_NUMBER = 100;
        String rules = "What is the result of the expression?";
        String[][] questionsAndAnswers = new String[Engine.ROUNDS_COUNT][2];
        String[] operations = new String[3];
        operations[0] = "+";
        operations[1] = "-";
        operations[2] = "*";
        for (var i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int randomNumber1;
            int randomNumber2;
            int randomOperation = ThreadLocalRandom.current().nextInt(0, operations.length);
            String operation = operations[randomOperation];
            if (operation.equals("*")) {
                randomNumber1 =
                        ThreadLocalRandom.current()
                                .nextInt(2, FIRST_MAX_NUMBER_FOR_MULTIPLICATION + 1);
                randomNumber2 =
                        ThreadLocalRandom.current().nextInt(2, MAX_NUMBER_FOR_MULTIPLICATION + 1);
            } else {
                randomNumber1 = ThreadLocalRandom.current().nextInt(0, MAX_NUMBER + 1);
                randomNumber2 = ThreadLocalRandom.current().nextInt(0, MAX_NUMBER + 1);
            }
            questionsAndAnswers[i][0] = randomNumber1 + " " + operation + " " + randomNumber2;
            questionsAndAnswers[i][1] = calculate(randomNumber1, randomNumber2, operation) + "";
        }
        Engine.runGame(rules, questionsAndAnswers);
    }
}
