/** Program entry point. */
public class Main {

    public static void main(String[] args) {
        QuizEngine engine = new QuizEngine();
        String username = engine.askUsername();
        do {
            engine.playGame(username);
        } while (engine.askPlayAgain());
        engine.showStatistics();
    }
}