import java.time.LocalDateTime;

/** The result of a completed game. */
public class GameRecord {

    private final String username;
    private final LocalDateTime endDateTime;
    private final int correctCount;
    private final int incorrectCount;

    public GameRecord(String username, LocalDateTime endDateTime,
                      int correctCount, int incorrectCount) {
        this.username = username;
        this.endDateTime = endDateTime;
        this.correctCount = correctCount;
        this.incorrectCount = incorrectCount;
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public int getIncorrectCount() {
        return incorrectCount;
    }
}