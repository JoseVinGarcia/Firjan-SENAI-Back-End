// Herança e polimorfismo
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Figura> figuras = new ArrayList<>();

        figuras.add(new Circulo());
        figuras.add(new Quadrado());

        for (Figura figure : figuras){
            figure.desenharFig();
        }
    }
}
