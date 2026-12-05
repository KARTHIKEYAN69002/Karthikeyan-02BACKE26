import java.util.Scanner;

public class CricketStatsDynamic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of players: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        String[] players = new String[n];
        int[] runs = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter name of player " + (i + 1) + ": ");
            players[i] = scanner.nextLine();

            System.out.print("Enter runs scored by " + players[i] + ": ");
            runs[i] = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.println("\n--- Player Scores ---");
        for (int i = 0; i < n; i++) {
            System.out.println(players[i] + ": " + runs[i] + " runs");
        }

        if (n > 0) {
            int maxRuns = runs[0];
            String highestScorer = players[0];
            int totalScore = 0;

            for (int i = 0; i < n; i++) {
                if (runs[i] > maxRuns) {
                    maxRuns = runs[i];
                    highestScorer = players[i];
                }
                totalScore += runs[i];
            }

            System.out.println("\n--- Highest Scorer ---");
            System.out.println(highestScorer + " (" + maxRuns + " runs)");

            System.out.println("\n--- Players who scored more than 50 ---");
            boolean foundOver50 = false;
            for (int i = 0; i < n; i++) {
                if (runs[i] > 50) {
                    System.out.println(players[i] + " (" + runs[i] + " runs)");
                    foundOver50 = true;
                }
            }
            if (!foundOver50) {
                System.out.println("None");
            }

            System.out.println("\n--- Total Team Score ---");
            System.out.println(totalScore + " runs");
        }

        scanner.close();
    }
}
