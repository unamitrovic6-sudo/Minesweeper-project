package minesweeper.analysis;

import java.io.IOException;

public class TestMatchesAnalysis {

    private static final String CSV_FILE = "matches.csv";

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║       MINESWEEPER  TELEMETRY  REPORT             ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        
        MatchDataset dataset;
        try {
            dataset = MatchFactory.parseDataset(CSV_FILE);
        } catch (IOException e) {
            System.err.println("ERROR: Could not read '" + CSV_FILE + "'.");
            System.err.println("Make sure you have run GamesSimulator first.");
            System.err.println("Details: " + e.getMessage());
            return;
        }

        System.out.println("  Dataset loaded: " + dataset.size() + " matches");
        System.out.println();

        
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  1. BOT WIN-RATE OVERVIEW                       │");
        System.out.println("└─────────────────────────────────────────────────┘");
        double winRate = dataset.getWinRatePercent();
        System.out.printf("  Overall win rate : %.2f%%%n", winRate);
        System.out.println();

        
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  2. AVERAGE CLICKS BY RESULT                    │");
        System.out.println("└─────────────────────────────────────────────────┘");
        Double avgVictoryClicks = dataset.getAverageClicksByResult("VICTORY");
        Double avgDefeatClicks  = dataset.getAverageClicksByResult("DEFEAT");
        System.out.printf("  Avg clicks on VICTORY : %.2f%n", avgVictoryClicks);
        System.out.printf("  Avg clicks on DEFEAT  : %.2f%n", avgDefeatClicks);
        System.out.println();

        
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  3. MATCH WITH HIGHEST CLICK RATE               │");
        System.out.println("└─────────────────────────────────────────────────┘");
        MatchSummary highestClickRate = dataset.getMatchWithHighestClickRate();
        if (highestClickRate != null) {
            double clickRate = (double) highestClickRate.getTotalClicks()
                               / Math.max(1L, highestClickRate.getTimeMs());
            System.out.printf("  Match ID     : %d%n",  highestClickRate.getMatchId());
            System.out.printf("  Bot Type     : %s%n",  highestClickRate.getBotType());
            System.out.printf("  Result       : %s%n",  highestClickRate.getResult());
            System.out.printf("  Time (ms)    : %d%n",  highestClickRate.getTimeMs());
            System.out.printf("  Total Clicks : %d%n",  highestClickRate.getTotalClicks());
            System.out.printf("  Click Rate   : %.4f clicks/ms%n", clickRate);
        } else {
            System.out.println("  No data available.");
        }
        System.out.println();

        
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  4. HALL OF FAME — FEWEST CLICKS                │");
        System.out.println("└─────────────────────────────────────────────────┘");
        MatchSummary fewestClicks = dataset.getMatchWithFewestClicks();
        if (fewestClicks != null) {
            System.out.printf("  Match ID     : %d%n",  fewestClicks.getMatchId());
            System.out.printf("  Bot Type     : %s%n",  fewestClicks.getBotType());
            System.out.printf("  Result       : %s%n",  fewestClicks.getResult());
            System.out.printf("  Time (ms)    : %d%n",  fewestClicks.getTimeMs());
            System.out.printf("  Total Clicks : %d%n",  fewestClicks.getTotalClicks());
        } else {
            System.out.println("  No data available.");
        }
        System.out.println();

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║              END OF REPORT                       ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
    }
}
