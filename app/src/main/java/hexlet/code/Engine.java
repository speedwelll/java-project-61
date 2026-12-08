package hexlet.code;

import java.util.Scanner;

public class Engine {
    public static final int ROUNDS_COUNT = 3;

    public static void runGame(String rules, String[] questions, String[] answers) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String name = scanner.next();
        System.out.println("Hello, " + name + "!");
        System.out.println(rules);
        for (var i = 0; i < ROUNDS_COUNT; i++) {
            System.out.println("Question: " + questions[i]);
            System.out.print("Your answer: ");
            String answer = scanner.next();
            if (answers[i].equals(answer)) {
                System.out.println("Correct!");
            } else {
                System.out.println(
                        "'"
                                + answer
                                + "' is the wrong answer ;(. The correct answer was '"
                                + answers[i]
                                + "'.\n"
                                + "Let's try again, "
                                + name
                                + "!");
                return;
            }
        }
        System.out.println("Congratulations, " + name + "!");
    }
}
