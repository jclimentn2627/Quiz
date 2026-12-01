import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

/** Game logic, input validation and statistics. */
public class QuizEngine {

    private static final int MIN_QUESTIONS = 5;
    // Final messages: edit them here.
    private static final String LOW_MESSAGE = "Bon començament! Cada intent t'ajuda a aprendre.";
    private static final String MEDIUM_MESSAGE = "Vas per bon camí! Continua aprenent.";
    private static final String HIGH_MESSAGE = "Molt bé! Saps cuidar força bé una mascota.";
    private static final String PERFECT_MESSAGE = "Perfecte! Has encertat totes les preguntes.";
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final QuestionBank questionBank;
    private final Scanner scanner;
    private final ArrayList<GameRecord> history;

    public QuizEngine() {
        questionBank = new QuestionBank();
        scanner = new Scanner(System.in);
        history = new ArrayList<>();
    }

    public String askUsername() {
        String username = readLine("Nom d'usuari: ");
        while (username.isEmpty()) {
            username = readLine("El nom no pot estar buit. Nom d'usuari: ");
        }
        return username;
    }

    public void playGame(String username) {
        String category = askCategory();
        int total = askQuestionCount(questionBank.getQuestionCount(category));
        int correct = 0;
        for (Question question : questionBank.getRandomQuestions(category, total)) {
            showQuestion(question);
            if (question.isCorrectAnswer(askAnswer())) {
                correct++;
                System.out.println("Correcte!");
            } else {
                System.out.println("Incorrecte.");
            }
        }
        history.add(new GameRecord(username, LocalDateTime.now(), correct, total - correct));
        System.out.println("\n" + getFeedbackMessage(correct, total));
        System.out.println("Correctes: " + correct + " | Incorrectes: " + (total - correct));
    }

    /**
     * Returns the final message with the percentage.
     * Decimal ranges: above 33% is medium, above 66% is high.
     */
    public String getFeedbackMessage(int correct, int total) {
        double percentage = correct * 100.0 / total;
        String message;
        if (correct == total) {
            message = PERFECT_MESSAGE;
        } else if (percentage > 66) {
            message = HIGH_MESSAGE;
        } else if (percentage > 33) {
            message = MEDIUM_MESSAGE;
        } else {
            message = LOW_MESSAGE;
        }
        return String.format("%s (%.2f%%)", message, percentage);
    }

    /** Returns true to play again and false to exit. */
    public boolean askPlayAgain() {
        while (true) {
            String input = readLine("\nVols tornar a jugar? (S/N): ");
            if (input.equalsIgnoreCase("S")) {
                return true;
            }
            if (input.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Error: escriu S o N.");
        }
    }

    public void showStatistics() {
        System.out.println("\n=== ESTADÍSTIQUES ===");
        for (GameRecord record : history) {
            System.out.println(record.getUsername()
                    + " | " + record.getEndDateTime().format(DATE_FORMAT)
                    + " | Correctes: " + record.getCorrectCount()
                    + " | Incorrectes: " + record.getIncorrectCount());
        }
    }

    private String askCategory() {
        while (true) {
            String input = readLine("\n1. " + QuestionBank.CAT_CATEGORY
                    + "\n2. " + QuestionBank.DOG_CATEGORY + "\nTria categoria: ");
            if (input.equals("1")) {
                return QuestionBank.CAT_CATEGORY;
            }
            if (input.equals("2")) {
                return QuestionBank.DOG_CATEGORY;
            }
            System.out.println("Error: escriu 1 o 2.");
        }
    }

    private int askQuestionCount(int maximum) {
        while (true) {
            String input = readLine("Quantes preguntes vols? ("
                    + MIN_QUESTIONS + "-" + maximum + "): ");
            try {
                int amount = Integer.parseInt(input);
                if (amount >= MIN_QUESTIONS && amount <= maximum) {
                    return amount;
                }
            } catch (NumberFormatException e) {
                // Not a number: the error below is shown.
            }
            System.out.println("Error: número no vàlid.");
        }
    }

    private char askAnswer() {
        while (true) {
            String input = readLine("Resposta (A/B/C): ").toUpperCase();
            if (input.equals("A") || input.equals("B") || input.equals("C")) {
                return input.charAt(0);
            }
            System.out.println("Error: només pots escriure A, B o C.");
        }
    }

    private void showQuestion(Question question) {
        System.out.println("\n" + question.getText());
        for (Answer answer : question.getAnswers()) {
            System.out.println(answer.getLabel() + ") " + answer.getText());
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}