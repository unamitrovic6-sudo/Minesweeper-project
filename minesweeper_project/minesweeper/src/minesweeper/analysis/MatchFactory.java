package minesweeper.analysis;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class MatchFactory {

   
    public static MatchSummary parseMatch(String csvLine) {
        if (csvLine == null || csvLine.isBlank()) {
            throw new IllegalArgumentException("CSV line must not be null or blank.");
        }

        String[] parts = csvLine.split(",", -1);
        if (parts.length != 5) {
            throw new IllegalArgumentException(
                "Expected 5 comma-separated fields, found " + parts.length +
                " in line: [" + csvLine + "]");
        }

        try {
            int    matchId     = Integer.parseInt(parts[0].trim());
            String botType     = parts[1].trim();
            String result      = parts[2].trim();
            long   timeMs      = Long.parseLong(parts[3].trim());
            int    totalClicks = Integer.parseInt(parts[4].trim());

            return new MatchSummary(matchId, botType, result, timeMs, totalClicks);

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Could not parse numeric field in line: [" + csvLine + "]. " + e.getMessage());
        }
    }

   
    public static MatchDataset parseDataset(String csvFilePath) throws IOException {
        MatchDataset dataset = new MatchDataset();

        try (BufferedReader reader = new BufferedReader(new FileReader(csvFilePath))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
               
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                if (line.isBlank()) continue;

                MatchSummary match = parseMatch(line);
                dataset.addMatch(match);
            }
        }

        return dataset;
    }
}
