import java.time.LocalDateTime;

public class GameRecord {
    private String nom;
    private LocalDateTime tempsFinalitzacio;
    private int numIncorrectes;

    public GameRecord(String nom, LocalDateTime tempsFinalitzacio, int numIncorrectes) {
        this.nom = nom;
        this.tempsFinalitzacio = tempsFinalitzacio;
        this.numIncorrectes = numIncorrectes;
    }

    public String getNom() {
        return nom;
    }

    public LocalDateTime getTempsFinalitzacio() {
        return tempsFinalitzacio;
    }

    public int getNumIncorrectes() {
        return numIncorrectes;
    }
}
