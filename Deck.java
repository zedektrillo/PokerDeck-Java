import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    // Atributos requeridos (Collection Framework)
    private List<Card> cards;
    private final String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};

    public Deck() {
        this.cards = new ArrayList<>();
        inicializarMazo();
    }

    private void inicializarMazo() {
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q", "K"};
        for (String p : palos) {
            String c = (p.equals("Corazones") || p.equals("Diamantes")) ? "Rojo" : "Negro";
            for (String v : valores) {
                cards.add(new Card(p, c, v));
            }
        }
    }

    // 6a. Mezclar el deck
    public void shuffle() {
        Collections.shuffle(cards);
        System.out.println("Se mezcló el Deck.");
    }

    // 6b. Mostrar y remover la primera carta
    public void head() {
        if (!cards.isEmpty()) {
            Card card = cards.remove(0);
            System.out.println(card);
            System.out.println("Quedan " + cards.size() + " cartas en deck");
        }
    }

    // 6c. Mostrar y remover una carta al azar
    public void pick() {
        if (!cards.isEmpty()) {
            Random r = new Random();
            Card card = cards.remove(r.nextInt(cards.size()));
            System.out.println(card);
            System.out.println("Quedan " + cards.size() + " cartas en deck");
        }
    }

    // 6d. Regresar mano de 5 cartas
    public void hand() {
        if (cards.size() >= 5) {
            for (int i = 0; i < 5; i++) {
                System.out.println(cards.remove(0));
            }
            System.out.println("Quedan " + cards.size() + " cartas en deck");
        }
    }
}