import java.time.LocalDateTime;

/** El resultat d'una partida acabada. */
public class GameRecord {

    private final String nomUsuari;
    private final LocalDateTime dataHoraFinal;
    private final int totalCorrectes;
    private final int totalIncorrectes;

    public GameRecord(String nomUsuari, LocalDateTime dataHoraFinal,
                      int totalCorrectes, int totalIncorrectes) {
        this.nomUsuari = nomUsuari;
        this.dataHoraFinal = dataHoraFinal;
        this.totalCorrectes = totalCorrectes;
        this.totalIncorrectes = totalIncorrectes;
    }

    public String obtenirNomUsuari() {
        return nomUsuari;
    }

    public LocalDateTime obtenirDataHoraFinal() {
        return dataHoraFinal;
    }

    public int obtenirTotalCorrectes() {
        return totalCorrectes;
    }

    public int obtenirTotalIncorrectes() {
        return totalIncorrectes;
    }
}
