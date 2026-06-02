package minesweeper.analysis;


public class MatchSummary implements Comparable<MatchSummary> {

    private final int    matchId;
    private final String botType;
    private final String result;
    private final long   timeMs;
    private final int    totalClicks;

   
    public MatchSummary(int matchId, String botType, String result,
                        long timeMs, int totalClicks) {
        this.matchId     = matchId;
        this.botType     = botType;
        this.result      = result;
        this.timeMs      = timeMs;
        this.totalClicks = totalClicks;
    }

    

    public int    getMatchId()     { return matchId;     }
    public String getBotType()     { return botType;     }
    public String getResult()      { return result;      }
    public long   getTimeMs()      { return timeMs;      }
    public int    getTotalClicks() { return totalClicks; }

   
    public int compareTo(MatchSummary other) {
        return Long.compare(this.timeMs, other.timeMs);
    }

    
    public String toString() {
        return String.format(
            "MatchSummary{matchId=%d, botType='%s', result='%s', timeMs=%d, totalClicks=%d}",
            matchId, botType, result, timeMs, totalClicks);
    }

    
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MatchSummary)) return false;
        MatchSummary that = (MatchSummary) o;
        return matchId == that.matchId;
    }

    
    public int hashCode() {
        return Integer.hashCode(matchId);
    }
}
