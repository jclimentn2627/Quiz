/** A quiz question with its category and three answers. */
public class Question {

    private final String text;
    private final String category;
    private final Answer[] answers;

    public Question(String text, String category, Answer[] answers) {
        this.text = text;
        this.category = category;
        this.answers = answers;
    }

    public String getText() {
        return text;
    }

    public String getCategory() {
        return category;
    }

    public Answer[] getAnswers() {
        return answers;
    }

    /** Returns true if the chosen label (any case) is the correct one. */
    public boolean isCorrectAnswer(char choice) {
        for (Answer answer : answers) {
            if (answer.getLabel() == Character.toUpperCase(choice)) {
                return answer.isCorrect();
            }
        }
        return false;
    }
}