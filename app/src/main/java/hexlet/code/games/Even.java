package hexlet.code.games;

import hexlet.code.Engine;
import java.util.concurrent.ThreadLocalRandom;

public class Even {
    public static void gameEven() {
        final int MAX_NUMBER = 100;
        String rules = "Answer 'yes' if the number is even, otherwise answer 'no'.";
        String[][] questionsAndAnswers = new String[Engine.ROUNDS_COUNT][2];
        for (var i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int randomNumber = ThreadLocalRandom.current().nextInt(0, MAX_NUMBER + 1);
            questionsAndAnswers[i][0] = String.valueOf(randomNumber);
            if (randomNumber % 2 == 0) {
                questionsAndAnswers[i][1] = "yes";
            } else {
                questionsAndAnswers[i][1] = "no";
            }
        }
        Engine.runGame(rules, questionsAndAnswers);
    }
}
