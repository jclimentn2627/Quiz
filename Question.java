public class Question {
    private String text;
    private String categoria;
    private Answer[] answers;

    public String getText() {
        return text;
    }

    public String getCategoria() {
        return categoria;
    }

    public Answer[] getAnswers() {
        return answers;
    }

    public boolean esCorrecte(char choice) {
        for (Answer answer : answers) {
        }
        return false;
    }

    public Question(String text, String categoria, Answer[] answers) {
        this.text = text;
        this.categoria = categoria;
        this.answers = answers;
    }
}
