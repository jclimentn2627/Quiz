/** Punt d'entrada del programa. */
public class Main {

    public static void main(String[] arguments) {
        QuizEngine motor = new QuizEngine();
        String nomUsuari = motor.demanarNomUsuari();
        do {
            motor.jugarPartida(nomUsuari);
        } while (motor.demanarTornarAJugar());
        motor.mostrarEstadistiques();
    }
}
