// Gato tambem herda as caracteristicas de Animal.
class Gato extends Animal {

    // Sobrescrita: o gato apresenta seu proprio comportamento.
    @Override
    public void emitirSom() {
        System.out.println("O gato mia: Miau!");
    }
}
