package minesweeper.analysis;

import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;


public class MatchDataset {

   
    private final SortedSet<MatchSummary> matches;

   
    public MatchDataset() {
        
        this.matches = new TreeSet<>(
            Comparator.comparingLong(MatchSummary::getTimeMs)
                      .thenComparingInt(MatchSummary::getMatchId)
        );
    }

    
    public void addMatch(MatchSummary match) {
        if (match == null) throw new IllegalArgumentException("Match must not be null.");
        matches.add(match);
    }

   
    public SortedSet<MatchSummary> getMatches() {
        return java.util.Collections.unmodifiableSortedSet(matches);
    }

    
    public int size() {
        return matches.size();
    }

   
    public Double getAverageClicksByResult(String result) {
        return matches.stream()
                .filter(m -> m.getResult().equals(result))
                .mapToInt(MatchSummary::getTotalClicks)
                .average()
                .orElse(0.0);
    }

   
    public MatchSummary getMatchWithHighestClickRate() {
        return matches.stream()
                .max(Comparator.comparingDouble(
                    m -> (double) m.getTotalClicks() / Math.max(1L, m.getTimeMs())
                ))
                .orElse(null);
    }

    
    public MatchSummary getMatchWithFewestClicks() {
        return matches.stream()
                .min(Comparator.comparingInt(MatchSummary::getTotalClicks)
                               .thenComparingInt(MatchSummary::getMatchId))
                .orElse(null);
    }

    
    public Double getWinRatePercent() {
        if (matches.isEmpty()) return 0.0;
        long victories = matches.stream()
                .filter(m -> "VICTORY".equals(m.getResult()))
                .count();
        return victories * 100.0 / matches.size();
    }
}
