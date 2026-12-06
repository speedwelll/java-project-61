package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Progression {
    public static String[] createProgression(int start, int step) {
        final int LENGTH_PROGRESSION = 10;
        String[] questions = new String[LENGTH_PROGRESSION];
        for (int i = 0; i < LENGTH_PROGRESSION; i++) {
            int currentElement = start + i * step;
            questions[i] = currentElement + "";
        }
        return questions;
    }

    public static void gameProgression(Scanner scan) {
        String rules = "What number is missing in the progression?";
        String[] answers = new String[Engine.ROUNDS_COUNT];
        String[] result = new String[Engine.ROUNDS_COUNT];
        for (var i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int start = ThreadLocalRandom.current().nextInt(2, 20 + 1);
            int step = ThreadLocalRandom.current().nextInt(2, 13 + 1);
            int skip = ThreadLocalRandom.current().nextInt(3, 8 + 1);
            String[] questions = createProgression(start, step);
            answers[i] = questions[skip];
            questions[skip] = "..";
            result[i] = String.join(" ", questions);
        }
        Engine.runGame(scan, rules, result, answers);
    }
}
