import java.util.Random;

/** Stores all the questions and returns random ones by category. */
public class QuestionBank {

    public static final String CAT_CATEGORY = "Cura de gats";
    public static final String DOG_CATEGORY = "Cura de gossos";

    private final Question[] catQuestions;
    private final Question[] dogQuestions;
    private final Random random = new Random();

    public QuestionBank() {
        catQuestions = loadCatQuestions();
        dogQuestions = loadDogQuestions();
    }

    public int getQuestionCount(String category) {
        return getQuestions(category).length;
    }

    /** Returns the requested number of random questions, without repeats. */
    public Question[] getRandomQuestions(String category, int amount) {
        Question[] copy = getQuestions(category).clone();
        if (amount < 0 || amount > copy.length) {
            throw new IllegalArgumentException("Invalid amount: " + amount);
        }
        Question[] selected = new Question[amount];
        for (int i = 0; i < amount; i++) {
            int j = i + random.nextInt(copy.length - i);
            selected[i] = copy[j];
            copy[j] = copy[i];
        }
        return selected;
    }

    private Question[] getQuestions(String category) {
        if (CAT_CATEGORY.equals(category)) {
            return catQuestions;
        }
        if (DOG_CATEGORY.equals(category)) {
            return dogQuestions;
        }
        throw new IllegalArgumentException("Unknown category: " + category);
    }

    private Question createQuestion(String text, String category, char correct,
                                    String optionA, String optionB, String optionC) {
        Answer[] answers = {
                new Answer('A', optionA, correct == 'A'),
                new Answer('B', optionB, correct == 'B'),
                new Answer('C', optionC, correct == 'C')
        };
        return new Question(text, category, answers);
    }

    private Question[] loadCatQuestions() {
        return new Question[] {
                createQuestion("Cada quant ha de tenir aigua fresca un gat?",
                        CAT_CATEGORY, 'C',
                        "Un cop a la setmana",
                        "Només a l'estiu",
                        "Sempre"),
                createQuestion("Quin aliment és perillós per a un gat?",
                        CAT_CATEGORY, 'A',
                        "La xocolata",
                        "El pinso per a gats",
                        "El menjar humit per a gats"),
                createQuestion("Cada quant s'han de treure els excrements del sorral?",
                        CAT_CATEGORY, 'C',
                        "Un cop al mes",
                        "Un cop a l'any",
                        "Cada dia"),
                createQuestion("Per què un gat necessita un rascador?",
                        CAT_CATEGORY, 'A',
                        "Per esmolar i cuidar les ungles",
                        "Per beure aigua",
                        "Per fer les seves necessitats"),
                createQuestion("Qui ha de revisar la salut d'un gat?",
                        CAT_CATEGORY, 'B',
                        "El carter",
                        "El veterinari",
                        "Ningú"),
                createQuestion("Quina planta és molt tòxica per als gats?",
                        CAT_CATEGORY, 'A',
                        "El lliri",
                        "L'herba gatera",
                        "L'herba per a gats"),
                createQuestion("Què has de fer si un gat s'amaga?",
                        CAT_CATEGORY, 'B',
                        "Treure'l a la força",
                        "Deixar-lo tranquil i observar-lo",
                        "Cridar-lo ben fort"),
                createQuestion("Per a què serveixen les vacunes?",
                        CAT_CATEGORY, 'A',
                        "Per prevenir malalties",
                        "Per canviar el color del pèl",
                        "Per fer-lo créixer més"),
                createQuestion("Quin benefici té esterilitzar un gat?",
                        CAT_CATEGORY, 'C',
                        "Fa que no calgui alimentar-lo",
                        "Fa que no calgui anar al veterinari",
                        "Evita ventrades no desitjades"),
                createQuestion("Com has d'agafar un gat?",
                        CAT_CATEGORY, 'A',
                        "Amb suavitat, aguantant-li el cos",
                        "Per la cua",
                        "Per les orelles"),
                createQuestion("On has de posar el sorral?",
                        CAT_CATEGORY, 'A',
                        "En un lloc tranquil i accessible",
                        "Al costat del menjar",
                        "Dins d'un armari tancat"),
                createQuestion("Què indica normalment que un gat esbufegui?",
                        CAT_CATEGORY, 'C',
                        "Que vol jugar més",
                        "Que té ganes de banyar-se",
                        "Que està espantat o molest"),
                createQuestion("Què ajuda un gat que viu dins de casa a estar actiu?",
                        CAT_CATEGORY, 'B',
                        "Deixar-lo sempre sol",
                        "Jugar-hi cada dia",
                        "Donar-li més menjar"),
                createQuestion("Per què s'ha de raspallar un gat?",
                        CAT_CATEGORY, 'C',
                        "Per tallar-li els bigotis",
                        "Per treure-li la gana",
                        "Per treure el pèl mort"),
                createQuestion("Què has de fer si un gat no menja durant un dia sencer?",
                        CAT_CATEGORY, 'B',
                        "Esperar un mes",
                        "Avisar un adult i consultar el veterinari",
                        "Donar-li xocolata"),
                createQuestion("Com protegeixes un gat a casa si hi ha finestres altes?",
                        CAT_CATEGORY, 'C',
                        "Deixant-les obertes",
                        "Posant-hi el seu llit a la vora",
                        "Posant-hi proteccions"),
                createQuestion("Per a què serveix el microxip?",
                        CAT_CATEGORY, 'B',
                        "Per alimentar-lo",
                        "Per identificar el gat",
                        "Per ensenyar-li a parlar"),
                createQuestion("Quina és una bona manera d'aconseguir un gat?",
                        CAT_CATEGORY, 'A',
                        "Adoptar-lo en una protectora",
                        "Agafar-lo sense permís",
                        "Triar-lo només per impuls"),
                createQuestion("Què s'ha de pensar abans d'adoptar un gat?",
                        CAT_CATEGORY, 'B',
                        "Només de quin color és",
                        "Si el podrem cuidar durant tota la vida",
                        "Només si queda bé a les fotos"),
                createQuestion("Es pot abandonar un gat quan marxem de vacances?",
                        CAT_CATEGORY, 'B',
                        "Sí, sempre",
                        "No, cal organitzar qui el cuidarà",
                        "Sí, si és adult"),
        };
    }

    private Question[] loadDogQuestions() {
        return new Question[] {
                createQuestion("Què necessita tenir sempre a l'abast un gos?",
                        DOG_CATEGORY, 'C',
                        "Llaminadures",
                        "Una pilota nova",
                        "Aigua fresca"),
                createQuestion("Quin aliment és perillós per a un gos?",
                        DOG_CATEGORY, 'B',
                        "El pinso per a gossos",
                        "La xocolata",
                        "El menjar humit per a gossos"),
                createQuestion("Com és millor ensenyar un gos?",
                        DOG_CATEGORY, 'C',
                        "Pegant-li",
                        "Cridant-li",
                        "Premiant les bones conductes"),
                createQuestion("Cada quant necessita sortir a passejar un gos?",
                        DOG_CATEGORY, 'C',
                        "Un cop al mes",
                        "Només els diumenges",
                        "Cada dia"),
                createQuestion("Què has de portar per recollir els excrements?",
                        DOG_CATEGORY, 'B',
                        "No cal portar res",
                        "Bosses",
                        "Només la corretja"),
                createQuestion("Què has de fer abans de tocar el gos d'una altra persona?",
                        DOG_CATEGORY, 'B',
                        "Córrer cap a ell",
                        "Demanar permís",
                        "Abraçar-lo de cop"),
                createQuestion("Què has de fer si un gos grunyeix?",
                        DOG_CATEGORY, 'B',
                        "Acostar-hi la cara",
                        "Deixar-li espai i avisar un adult",
                        "Prendre-li el menjar"),
                createQuestion("Quin perill té deixar un gos dins d'un cotxe al sol?",
                        DOG_CATEGORY, 'A',
                        "Pot patir un cop de calor",
                        "Cap, si és poca estona",
                        "Només que s'avorreixi"),
                createQuestion("Per què són importants les vacunes?",
                        DOG_CATEGORY, 'A',
                        "Prevenen malalties",
                        "Ensenyen ordres",
                        "Substitueixen el menjar"),
                createQuestion("Qui ha de fer les revisions de salut d'un gos?",
                        DOG_CATEGORY, 'C',
                        "El veí",
                        "Ningú",
                        "El veterinari"),
                createQuestion("Què vol dir socialitzar un cadell?",
                        DOG_CATEGORY, 'A',
                        "Acostumar-lo de manera positiva a persones i entorns",
                        "Deixar-lo sempre sol",
                        "Obligar-lo a acostar-se al que li fa por"),
                createQuestion("Quina durada convé que tinguin les sessions d'ensinistrament?",
                        DOG_CATEGORY, 'A',
                        "Curtes i freqüents",
                        "De moltes hores",
                        "Un sol cop a l'any"),
                createQuestion("Per a què serveix el microxip?",
                        DOG_CATEGORY, 'A',
                        "Per identificar el gos",
                        "Per fer-lo obeir",
                        "Per passejar-lo"),
                createQuestion("Què has de fer mentre un gos menja?",
                        DOG_CATEGORY, 'B',
                        "Estirar-li la cua",
                        "Deixar-lo tranquil",
                        "Treure-li el plat per jugar"),
                createQuestion("Què és important quan fa molta calor?",
                        DOG_CATEGORY, 'A',
                        "Passejar a les hores fresques i portar aigua",
                        "Córrer al migdia",
                        "Treure-li l'aigua"),
                createQuestion("Què has de fer si el gos està malalt?",
                        DOG_CATEGORY, 'A',
                        "Avisar un adult i consultar el veterinari",
                        "Donar-li medicaments de persones",
                        "Fer-lo córrer"),
                createQuestion("Què cal fer quan el gos aprèn una ordre?",
                        DOG_CATEGORY, 'B',
                        "Castigar-lo",
                        "Felicitar-lo o premiar-lo",
                        "No donar-li aigua"),
                createQuestion("Quina és una bona manera d'aconseguir un gos?",
                        DOG_CATEGORY, 'B',
                        "Agafar-lo sense permís",
                        "Adoptar-lo en una protectora",
                        "Triar-lo només per impuls"),
                createQuestion("Què s'ha de valorar abans d'adoptar un gos?",
                        DOG_CATEGORY, 'C',
                        "Només el color",
                        "Només la moda",
                        "El temps, l'espai i els diners disponibles"),
                createQuestion("Quant dura el compromís d'adoptar un gos?",
                        DOG_CATEGORY, 'C',
                        "Fins que creixi",
                        "Només un estiu",
                        "Tota la vida del gos"),
        };
    }
}
