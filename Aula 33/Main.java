package org.example;

public class Main {

    public static void main(String[] args) {

        // 1. Criamos um objeto da classe Microfone.
        Microfone meuMicrofone = new Microfone();

        // 2. Criamos um objeto Cantor e entregamos o microfone a ele.
        // Aqui acontece a injeção de dependência pelo construtor.
        Cantor cantor = new Cantor(meuMicrofone);

        // 3. Chamamos o método cantar do objeto Cantor.
        cantor.cantar();
    }
}
