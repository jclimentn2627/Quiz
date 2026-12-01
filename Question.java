/** Una sola pregunta quiz */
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

    /** Retorna si es vertader */
    public boolean isCorrectAnswer(char choice) {
        for (Answer answer : answers) {
            if (answer.getLabel() == Character.toUpperCase(choice)) {
                return answer.isCorrect();
            }
        }
        return false;
    }
}