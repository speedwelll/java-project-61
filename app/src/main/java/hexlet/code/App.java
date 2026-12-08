package hexlet.code;

import hexlet.code.games.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print(
                """
                Please enter the game number and press Enter.
                1 - Greet
                2 - Even
                3 - Calc
                4 - GCD
                5 - Progression
                6 - Prime
                0 - Exit
                """);
        System.out.print("Your choice: ");
        int choice = scan.nextInt();

        switch (choice) {
            case 0 -> {}
            case 1 -> Cli.greet();
            case 2 -> Even.gameEven();
            case 3 -> Calc.gameCalc();
            case 4 -> GCD.gameGCD();
            case 5 -> Progression.gameProgression();
            case 6 -> Prime.gamePrime();
            default -> System.out.println("There is no such choice");
        }
    }
}
