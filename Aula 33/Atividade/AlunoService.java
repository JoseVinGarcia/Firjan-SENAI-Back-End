// AlunoService.java

// INJEÇÃO DE DEPENDÊNCIA:
// É quando uma classe recebe de outra um objeto
// de que precisa para realizar seu trabalho,
// em vez de criá-lo dentro dela.
// Neste exemplo, o Main entrega o repositório ao serviço
// por meio do construtor da classe AlunoService.

package org.example;

// O serviço precisa do repositório para salvar o Aluno
public class AlunoService {

    // Esse atributo vai referenciar a classe AlunoRepository
    AlunoRepository repository;

    // E já cria um construtor que usa o Repositório referenciado
    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(String nome){
        System.out.println("Iniciando cadastro do aluno...");
        // Aqui usamos o método SALVAR do repositório
        repository.salvar(nome);
        System.out.println("Cadastro concluído!");
    }
}
