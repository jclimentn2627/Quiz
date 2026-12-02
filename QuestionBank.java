import java.util.Random;

// Guarda totes les preguntes i en retorna d'aleatòries per categoria. //
public class QuestionBank {

    public static final String CATEGORIA_GATS = "Cura de gats";
    public static final String CATEGORIA_GOSSOS = "Cura de gossos";

    private final Question[] preguntesGats;
    private final Question[] preguntesGossos;
    private final Random aleatori = new Random();

    public QuestionBank() {
        preguntesGats = carregarPreguntesGats();
        preguntesGossos = carregarPreguntesGossos();
    }

    public int obtenirNombrePreguntes(String categoria) {
        return obtenirPreguntes(categoria).length;
    }

    // Retorna la quantitat demanada de preguntes aleatòries, sense repeticions.
    public Question[] obtenirPreguntesAleatories(String categoria, int quantitat) {
        Question[] copia = obtenirPreguntes(categoria).clone();
        if (quantitat < 0 || quantitat > copia.length) {
            throw new IllegalArgumentException("Quantitat no vàlida: " + quantitat);
        }
        Question[] seleccionades = new Question[quantitat];
        for (int i = 0; i < quantitat; i++) {
            int j = i + aleatori.nextInt(copia.length - i);
            seleccionades[i] = copia[j];
            copia[j] = copia[i];
        }
        return seleccionades;
    }

    //Retorna l'Array que pertany
    private Question[] obtenirPreguntes(String categoria) {
        if (CATEGORIA_GATS.equals(categoria)) {
            return preguntesGats;
        }
        if (CATEGORIA_GOSSOS.equals(categoria)) {
            return preguntesGossos;
        }
        throw new IllegalArgumentException("Categoria desconeguda: " + categoria);
    }

    private Question crearPregunta(String text, String categoria, char correcta,
                                   String opcioA, String opcioB, String opcioC) {
        Answer[] respostes = {
                new Answer('A', opcioA, correcta == 'A'),
                new Answer('B', opcioB, correcta == 'B'),
                new Answer('C', opcioC, correcta == 'C')
        };
        return new Question(text, categoria, respostes);
    }

    // Carregar totes les preguntes a l'Array Question[] + resposta correcta
    private Question[] carregarPreguntesGats() {
        return new Question[] {
                crearPregunta("Cada quant ha de tenir aigua fresca un gat?",
                        CATEGORIA_GATS, 'C',
                        "Un cop a la setmana",
                        "Només a l'estiu",
                        "Sempre"),
                crearPregunta("Quin aliment és perillós per a un gat?",
                        CATEGORIA_GATS, 'A',
                        "La xocolata",
                        "El pinso per a gats",
                        "El menjar humit per a gats"),
                crearPregunta("Cada quant s'han de treure els excrements del sorral?",
                        CATEGORIA_GATS, 'C',
                        "Un cop al mes",
                        "Un cop a l'any",
                        "Cada dia"),
                crearPregunta("Per què un gat necessita un rascador?",
                        CATEGORIA_GATS, 'A',
                        "Per esmolar i cuidar les ungles",
                        "Per beure aigua",
                        "Per fer les seves necessitats"),
                crearPregunta("Qui ha de revisar la salut d'un gat?",
                        CATEGORIA_GATS, 'B',
                        "El carter",
                        "El veterinari",
                        "Ningú"),
                crearPregunta("Quina planta és molt tòxica per als gats?",
                        CATEGORIA_GATS, 'A',
                        "El lliri",
                        "L'herba gatera",
                        "L'herba per a gats"),
                crearPregunta("Què has de fer si un gat s'amaga?",
                        CATEGORIA_GATS, 'B',
                        "Treure'l a la força",
                        "Deixar-lo tranquil i observar-lo",
                        "Cridar-lo ben fort"),
                crearPregunta("Per a què serveixen les vacunes?",
                        CATEGORIA_GATS, 'A',
                        "Per prevenir malalties",
                        "Per canviar el color del pèl",
                        "Per fer-lo créixer més"),
                crearPregunta("Quin benefici té esterilitzar un gat?",
                        CATEGORIA_GATS, 'C',
                        "Fa que no calgui alimentar-lo",
                        "Fa que no calgui anar al veterinari",
                        "Evita ventrades no desitjades"),
                crearPregunta("Com has d'agafar un gat?",
                        CATEGORIA_GATS, 'A',
                        "Amb suavitat, aguantant-li el cos",
                        "Per la cua",
                        "Per les orelles"),
                crearPregunta("On has de posar el sorral?",
                        CATEGORIA_GATS, 'A',
                        "En un lloc tranquil i accessible",
                        "Al costat del menjar",
                        "Dins d'un armari tancat"),
                crearPregunta("Què indica normalment que un gat esbufegui?",
                        CATEGORIA_GATS, 'C',
                        "Que vol jugar més",
                        "Que té ganes de banyar-se",
                        "Que està espantat o molest"),
                crearPregunta("Què ajuda un gat que viu dins de casa a estar actiu?",
                        CATEGORIA_GATS, 'B',
                        "Deixar-lo sempre sol",
                        "Jugar-hi cada dia",
                        "Donar-li més menjar"),
                crearPregunta("Per què s'ha de raspallar un gat?",
                        CATEGORIA_GATS, 'C',
                        "Per tallar-li els bigotis",
                        "Per treure-li la gana",
                        "Per treure el pèl mort"),
                crearPregunta("Què has de fer si un gat no menja durant un dia sencer?",
                        CATEGORIA_GATS, 'B',
                        "Esperar un mes",
                        "Avisar un adult i consultar el veterinari",
                        "Donar-li xocolata"),
                crearPregunta("Com protegeixes un gat a casa si hi ha finestres altes?",
                        CATEGORIA_GATS, 'C',
                        "Deixant-les obertes",
                        "Posant-hi el seu llit a la vora",
                        "Posant-hi proteccions"),
                crearPregunta("Per a què serveix el microxip?",
                        CATEGORIA_GATS, 'B',
                        "Per alimentar-lo",
                        "Per identificar el gat",
                        "Per ensenyar-li a parlar"),
                crearPregunta("Quina és una bona manera d'aconseguir un gat?",
                        CATEGORIA_GATS, 'A',
                        "Adoptar-lo en una protectora",
                        "Agafar-lo sense permís",
                        "Triar-lo només per impuls"),
                crearPregunta("Què s'ha de pensar abans d'adoptar un gat?",
                        CATEGORIA_GATS, 'B',
                        "Només de quin color és",
                        "Si el podrem cuidar durant tota la vida",
                        "Només si queda bé a les fotos"),
                crearPregunta("Es pot abandonar un gat quan marxem de vacances?",
                        CATEGORIA_GATS, 'B',
                        "Sí, sempre",
                        "No, cal organitzar qui el cuidarà",
                        "Sí, si és adult"),
        };
    }

    private Question[] carregarPreguntesGossos() {
        return new Question[] {
                crearPregunta("Què necessita tenir sempre a l'abast un gos?",
                        CATEGORIA_GOSSOS, 'C',
                        "Llaminadures",
                        "Una pilota nova",
                        "Aigua fresca"),
                crearPregunta("Quin aliment és perillós per a un gos?",
                        CATEGORIA_GOSSOS, 'B',
                        "El pinso per a gossos",
                        "La xocolata",
                        "El menjar humit per a gossos"),
                crearPregunta("Com és millor ensenyar un gos?",
                        CATEGORIA_GOSSOS, 'C',
                        "Pegant-li",
                        "Cridant-li",
                        "Premiant les bones conductes"),
                crearPregunta("Cada quant necessita sortir a passejar un gos?",
                        CATEGORIA_GOSSOS, 'C',
                        "Un cop al mes",
                        "Només els diumenges",
                        "Cada dia"),
                crearPregunta("Què has de portar per recollir els excrements?",
                        CATEGORIA_GOSSOS, 'B',
                        "No cal portar res",
                        "Bosses",
                        "Només la corretja"),
                crearPregunta("Què has de fer abans de tocar el gos d'una altra persona?",
                        CATEGORIA_GOSSOS, 'B',
                        "Córrer cap a ell",
                        "Demanar permís",
                        "Abraçar-lo de cop"),
                crearPregunta("Què has de fer si un gos grunyeix?",
                        CATEGORIA_GOSSOS, 'B',
                        "Acostar-hi la cara",
                        "Deixar-li espai i avisar un adult",
                        "Prendre-li el menjar"),
                crearPregunta("Quin perill té deixar un gos dins d'un cotxe al sol?",
                        CATEGORIA_GOSSOS, 'A',
                        "Pot patir un cop de calor",
                        "Cap, si és poca estona",
                        "Només que s'avorreixi"),
                crearPregunta("Per què són importants les vacunes?",
                        CATEGORIA_GOSSOS, 'A',
                        "Prevenen malalties",
                        "Ensenyen ordres",
                        "Substitueixen el menjar"),
                crearPregunta("Qui ha de fer les revisions de salut d'un gos?",
                        CATEGORIA_GOSSOS, 'C',
                        "El veí",
                        "Ningú",
                        "El veterinari"),
                crearPregunta("Què vol dir socialitzar un cadell?",
                        CATEGORIA_GOSSOS, 'A',
                        "Acostumar-lo de manera positiva a persones i entorns",
                        "Deixar-lo sempre sol",
                        "Obligar-lo a acostar-se al que li fa por"),
                crearPregunta("Quina durada convé que tinguin les sessions d'ensinistrament?",
                        CATEGORIA_GOSSOS, 'A',
                        "Curtes i freqüents",
                        "De moltes hores",
                        "Un sol cop a l'any"),
                crearPregunta("Per a què serveix el microxip?",
                        CATEGORIA_GOSSOS, 'A',
                        "Per identificar el gos",
                        "Per fer-lo obeir",
                        "Per passejar-lo"),
                crearPregunta("Què has de fer mentre un gos menja?",
                        CATEGORIA_GOSSOS, 'B',
                        "Estirar-li la cua",
                        "Deixar-lo tranquil",
                        "Treure-li el plat per jugar"),
                crearPregunta("Què és important quan fa molta calor?",
                        CATEGORIA_GOSSOS, 'A',
                        "Passejar a les hores fresques i portar aigua",
                        "Córrer al migdia",
                        "Treure-li l'aigua"),
                crearPregunta("Què has de fer si el gos està malalt?",
                        CATEGORIA_GOSSOS, 'A',
                        "Avisar un adult i consultar el veterinari",
                        "Donar-li medicaments de persones",
                        "Fer-lo córrer"),
                crearPregunta("Què cal fer quan el gos aprèn una ordre?",
                        CATEGORIA_GOSSOS, 'B',
                        "Castigar-lo",
                        "Felicitar-lo o premiar-lo",
                        "No donar-li aigua"),
                crearPregunta("Quina és una bona manera d'aconseguir un gos?",
                        CATEGORIA_GOSSOS, 'B',
                        "Agafar-lo sense permís",
                        "Adoptar-lo en una protectora",
                        "Triar-lo només per impuls"),
                crearPregunta("Què s'ha de valorar abans d'adoptar un gos?",
                        CATEGORIA_GOSSOS, 'C',
                        "Només el color",
                        "Només la moda",
                        "El temps, l'espai i els diners disponibles"),
                crearPregunta("Quant dura el compromís d'adoptar un gos?",
                        CATEGORIA_GOSSOS, 'C',
                        "Fins que creixi",
                        "Només un estiu",
                        "Tota la vida del gos"),
        };
    }
}
