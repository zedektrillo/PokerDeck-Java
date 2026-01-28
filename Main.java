public class Main {
    public static void main(String[] args) {
        // Creamos la instancia del Deck
        Deck mazo = new Deck();

        // Ejecutamos las pruebas según las instrucciones
        mazo.shuffle();

        System.out.println("\n--- Ejecutando Head ---");
        mazo.head();

        System.out.println("\n--- Ejecutando Pick ---");
        mazo.pick();

        System.out.println("\n--- Ejecutando Hand ---");
        mazo.hand();
    }
}