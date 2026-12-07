// Herança e polimorfismo
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Uma lista do tipo animal pode guardar objetos da classe filha
        ArrayList<Animal> animais = new ArrayList<>();

        // Criamos objetos de tipos diferentes
        animais.add(new Cachorro());
        animais.add(new Gato());
        animais.add(new Cachorro());

        // A mesma chamada executa comportamentos diferentes
        for (Animal animal : animais){
            animal.emitirSom();
        }
    }
}
