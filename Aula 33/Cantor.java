// INJEÇÃO DE DEPENDÊNCIA:
// É quando uma classe recebe de outra um objeto
// de que precisa para realizar seu trabalho,
// em vez de criá-lo dentro dela.
// Neste exemplo, o Main entrega o microfone ao cantor
// por meio do construtor da classe Cantor.
package org.example;

// O cantor precisa de um microfone para cantar.
public class Cantor {

    // Atributo que guarda a referência para um objeto da classe Microfone.
    Microfone microfone;

    // Construtor que recebe um objeto Microfone como parâmetro.
    public Cantor(Microfone microfone) {

        // Guarda o microfone recebido no atributo da classe Cantor.
        this.microfone = microfone;
    }

    // Método que representa a ação de cantar.
    public void cantar() {

        // Acessa o objeto microfone e executa o método ligar().
        microfone.ligar();

        // Exibe uma mensagem informando que o cantor está cantando.
        System.out.println("O cantor está cantando!");
    }
}