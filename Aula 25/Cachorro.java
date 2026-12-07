// Cachorro herda as caracteristicas de Animal.
class Cachorro extends Animal {

    // Sobrescrita: o cachorro apresenta seu proprio comportamento.
    @Override
    public void emitirSom() {
        System.out.println("O cachorro late: Au au!");
    }
}
