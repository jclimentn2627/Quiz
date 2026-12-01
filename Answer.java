/** Una de les opcions possibles d'una pregunta. */
public class Answer {

    private final char lletra;
    private final String text;
    private final boolean correcta;

    public Answer(char lletra, String text, boolean correcta) {
        this.lletra = lletra;
        this.text = text;
        this.correcta = correcta;
    }

    public char obtenirLletra() {
        return lletra;
    }

    public String obtenirText() {
        return text;
    }

    public boolean esCorrecta() {
        return correcta;
    }
}