import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.ArrayList;

/** Lògica del joc, validació de les entrades i estadístiques. */
public class QuizEngine {

    private static final int MINIM_PREGUNTES = 5;
    // Missatges finals: es poden modificar aquí.
    private static final String MISSATGE_BAIX = "Bon començament! Cada intent t'ajuda a aprendre.";
    private static final String MISSATGE_MITJA = "Vas per bon camí! Continua aprenent.";
    private static final String MISSATGE_ALT = "Molt bé! Saps cuidar força bé una mascota.";
    private static final String MISSATGE_PERFECTE = "Perfecte! Has encertat totes les preguntes.";
    private static final DateTimeFormatter FORMAT_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final QuestionBank bancPreguntes;
    private final ArrayList<GameRecord> historial;

    public QuizEngine() {
        bancPreguntes = new QuestionBank();
        historial = new ArrayList<>();
    }

    public String demanarNomUsuari() {
        String nomUsuari = llegirLinia("Nom d'usuari: ");
        while (nomUsuari.isEmpty()) {
            nomUsuari = llegirLinia("El nom no pot estar buit. Nom d'usuari: ");
        }
        return nomUsuari;
    }

    public void jugarPartida(String nomUsuari) {
        String categoria = demanarCategoria();
        int total = demanarNombrePreguntes(bancPreguntes.obtenirNombrePreguntes(categoria));
        int encerts = 0;
        for (Question pregunta : bancPreguntes.obtenirPreguntesAleatories(categoria, total)) {
            mostrarPregunta(pregunta);
            if (pregunta.esRespostaCorrecta(demanarResposta())) {
                encerts++;
                System.out.println("Correcte!");
            } else {
                System.out.println("Incorrecte.");
            }
        }
        historial.add(new GameRecord(nomUsuari, LocalDateTime.now(), encerts, total - encerts));
        System.out.println("\n" + obtenirMissatgeFinal(encerts, total));
        System.out.println("Correctes: " + encerts + " | Incorrectes: " + (total - encerts));
    }

    /**
     * Retorna el missatge final amb el percentatge.
     * Intervals amb decimals: més del 33% és mitjà i més del 66% és alt.
     */
    public String obtenirMissatgeFinal(int encerts, int total) {
        double percentatge = encerts * 100.0 / total;
        String missatge;
        if (encerts == total) {
            missatge = MISSATGE_PERFECTE;
        } else if (percentatge > 66) {
            missatge = MISSATGE_ALT;
        } else if (percentatge > 33) {
            missatge = MISSATGE_MITJA;
        } else {
            missatge = MISSATGE_BAIX;
        }
        return String.format("%s (%.2f%%)", missatge, percentatge);
    }

    /** Retorna true per tornar a jugar i false per sortir. */
    public boolean demanarTornarAJugar() {
        while (true) {
            String entrada = llegirLinia("\nVols tornar a jugar? (S/N): ");
            if (entrada.equalsIgnoreCase("S")) {
                return true;
            }
            if (entrada.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Error: escriu S o N.");
        }
    }

    public void mostrarEstadistiques() {
        System.out.println("\n=== ESTADÍSTIQUES ===");
        for (GameRecord registre : historial) {
            System.out.println(registre.obtenirNomUsuari()
                    + " | " + registre.obtenirDataHoraFinal().format(FORMAT_DATA)
                    + " | Correctes: " + registre.obtenirTotalCorrectes()
                    + " | Incorrectes: " + registre.obtenirTotalIncorrectes());
        }
    }

    private String demanarCategoria() {
        while (true) {
            String entrada = llegirLinia("\n1. " + QuestionBank.CATEGORIA_GATS
                    + "\n2. " + QuestionBank.CATEGORIA_GOSSOS + "\nTria categoria: ");
            if (entrada.equals("1")) {
                return QuestionBank.CATEGORIA_GATS;
            }
            if (entrada.equals("2")) {
                return QuestionBank.CATEGORIA_GOSSOS;
            }
            System.out.println("Error: escriu 1 o 2.");
        }
    }

    private int demanarNombrePreguntes(int maxim) {
        while (true) {
            String entrada = llegirLinia("Quantes preguntes vols? ("
                    + MINIM_PREGUNTES + "-" + maxim + "): ");
            try {
                int quantitat = Integer.parseInt(entrada);
                if (quantitat >= MINIM_PREGUNTES && quantitat <= maxim) {
                    return quantitat;
                }
            } catch (NumberFormatException e) {
                // No és un número: es mostra l'error de sota.
            }
            System.out.println("Error: número no vàlid.");
        }
    }

    private char demanarResposta() {
        while (true) {
            String entrada = llegirLinia("Resposta (A/B/C): ").toUpperCase();
            if (entrada.equals("A") || entrada.equals("B") || entrada.equals("C")) {
                return entrada.charAt(0);
            }
            System.out.println("Error: només pots escriure A, B o C.");
        }
    }

    private void mostrarPregunta(Question pregunta) {
        System.out.println("\n" + pregunta.obtenirText());
        for (Answer resposta : pregunta.obtenirRespostes()) {
            System.out.println(resposta.obtenirLletra() + ") " + resposta.obtenirText());
        }
    }

    private String llegirLinia(String peticio) {
        System.out.print(peticio);
        return Teclat.llegirString().trim();
    }
}
