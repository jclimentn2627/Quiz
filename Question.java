/** Una pregunta del joc amb la seva categoria i tres respostes. */
public class Question {

    private final String text;
    private final String categoria;
    private final Answer[] respostes;

    public Question(String text, String categoria, Answer[] respostes) {
        this.text = text;
        this.categoria = categoria;
        this.respostes = respostes;
    }

    public String obtenirText() {
        return text;
    }

    public String obtenirCategoria() {
        return categoria;
    }

    public Answer[] obtenirRespostes() {
        return respostes;
    }

    /** Retorna true si la lletra triada (majúscula o minúscula) és la correcta. */
    public boolean esRespostaCorrecta(char opcio) {
        for (Answer resposta : respostes) {
            if (resposta.obtenirLletra() == Character.toUpperCase(opcio)) {
                return resposta.esCorrecta();
            }
        }
        return false;
    }
}