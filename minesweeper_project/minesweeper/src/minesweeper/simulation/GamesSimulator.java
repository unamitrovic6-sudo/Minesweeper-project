package minesweeper.simulation;

import minesweeper.model.Board;
import minesweeper.model.GameOutcome;
import minesweeper.player.MyLinkedList;
import minesweeper.player.NodeMove;
import minesweeper.player.Player;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


public class GamesSimulator {

    
    private static final int TOTAL_MATCHES = 1000;
    private static final int BOARD_SIZE    = 8;
    private static final int NUM_MINES     = 6;
    private static final String BOT_TYPE   = "RandomBot";
    private static final String OUTPUT_CSV = "matches.csv";

    
    public static Player createBot(Board board) {
        return new Player(board);
    }

    
    public static void main(String[] args) {
        System.out.println("=== Minesweeper Mass Simulator ===");
        System.out.printf("Board: %dx%d  |  Mines: %d  |  Matches: %d%n%n",
                BOARD_SIZE, BOARD_SIZE, NUM_MINES, TOTAL_MATCHES);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_CSV))) {

            
            writer.write("MatchId,BotType,Result,TimeMs,TotalClicks");
            writer.newLine();

            int victories = 0;
            int defeats   = 0;

            for (int matchId = 1; matchId <= TOTAL_MATCHES; matchId++) {

                
                Board board = new Board(BOARD_SIZE, NUM_MINES);
                Player bot  = createBot(board);

                
                long startTime = System.currentTimeMillis();
                GameOutcome result = GameOutcome.IN_PROGRESS;

                while (result == GameOutcome.IN_PROGRESS) {
                    result = bot.playTurn();
                }

                long elapsedMs = System.currentTimeMillis() - startTime;

                
                int totalClicks = countClicks(bot.getMoveHistory());

                
                if (result == GameOutcome.VICTORY) victories++;
                else                               defeats++;

               
                String line = matchId + "," +
                              BOT_TYPE + "," +
                              result.name() + "," +
                              elapsedMs + "," +
                              totalClicks;
                writer.write(line);
                writer.newLine();

                
                if (matchId % 100 == 0) {
                    System.out.printf("  Completed %4d / %d matches  "
                            + "(V: %d | D: %d)%n",
                            matchId, TOTAL_MATCHES, victories, defeats);
                }
            }

            System.out.println();
            System.out.println("Simulation complete!");
            System.out.printf("  Victories : %d (%.1f%%)%n",
                    victories, victories * 100.0 / TOTAL_MATCHES);
            System.out.printf("  Defeats   : %d (%.1f%%)%n",
                    defeats, defeats * 100.0 / TOTAL_MATCHES);
            System.out.println("  Results written to: " + OUTPUT_CSV);

        } catch (IOException e) {
            System.err.println("ERROR writing CSV: " + e.getMessage());
        }
    }

    
    private static int countClicks(MyLinkedList history) {
        int count = 0;
        NodeMove current = history.getHead();
        while (current != null) {
            count++;
            current = current.getNext();
        }
        return count;
    }
}
