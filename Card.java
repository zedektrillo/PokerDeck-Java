public class Card {
    private String palo;
    private String color;
    private String valor;

    public Card(String palo, String color, String valor) {
        this.palo = palo;
        this.color = color;
        this.valor = valor;
    }

    @Override
    public String toString() {
        // Formato solicitado: {Palo},{Color},{Valor}
        return String.format("{%s},{%s},{%s}", palo, color, valor);
    }
}