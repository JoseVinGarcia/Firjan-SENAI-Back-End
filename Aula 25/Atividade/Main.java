// Atividade aula 25 - José Vinícius
// Aqui importamos os métodos e recursos do java
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

// Aqui criamos a classe principal PESSOA, que vai receber nome, idade e curso
class Pessoa {

    String nome;
    String idade;
    String curso;

}

// Aqui criamos a classe Aluno, que vai se extender da classe pessoa
class Aluno extends Pessoa {

// Essa classe Aluno tem o metodo gerarXML, que vai escrever os dados que inserirmos junto de um texto padrão de XML
    String gerarXML() {

        return "    <aluno>\\n" +
               "        <nome>" + nome + "</nome>\\n" +
               "        <idade>" + idade + "</idade>\\n" +
               "        <curso>" + curso + "</curso>\\n" +
               "    </aluno>";

    }

}

// Aqui comeca o bloco principal de codigo, o MAIN.
public class Main {

    public static void main(String[] args) {

// O Scanner teclado é onde criamos o novo teclado, que vai registrar tudo que digitarmos.
        Scanner teclado = new Scanner(System.in);

        // Essa é a lista que vai armazenar os dados no Aluno
        ArrayList<Aluno> alunos = new ArrayList<>();

        // E essa é a String vazia resposta, que será preenchida abaixo.
        String resposta;

        do {

            // Aqui criamos um novo objeto da Classe Aluno, e abaixo preenchemos os dados
            Aluno aluno = new Aluno();

            // teclado.nextLine() indica que o objeto teclado vai registrar tudo que foi digitado até o Enter
            System.out.println("Digite o nome do aluno:");
            aluno.nome = teclado.nextLine();

            System.out.println("Digite a idade do aluno:");
            aluno.idade = teclado.nextLine();

            System.out.println("Digite o curso do aluno:");
            aluno.curso = teclado.nextLine();

            // Por fim, adicionamos o objeto aluno na lista Alunos, criada acima.
            alunos.add(aluno);

            // O bloco abaixo é responsável por identificar se queremos adicionar mais um aluno
            // Se digitarmos S, o teclado irá identificar que sim, queremos, e vai registrar na String resposta.
            System.out.println("Deseja cadastrar outro aluno? (S/N)");
            resposta = teclado.nextLine();

        } while (resposta.equalsIgnoreCase("S"));

        // Aqui é onde iniciamos a criar o arquivo XML, com uma String para preencher no formato
        String xml = "<?xml version=\\\"1.0\\\" encoding=\\\"UTF-8\\\"?>\\n" +
                     "<alunos>\\n";

        // Aqui criamos um laço for que vai salvar cada registro de aluno na lista Alunos
        for (Aluno aluno : alunos) {

            xml += aluno.gerarXML() + "\\n";

        }

        // Aqui adicionamos o fim da lista no XML
        xml += "</alunos>";

        try {

            // Usamos a classe FileWriter para criar um novo arquivo XML
            FileWriter arquivo = new FileWriter("alunos_turma.xml");

            // Aqui gravamos efetivamente o conteudo
            arquivo.write(xml);

            arquivo.close();

            System.out.println("Arquivo XML gerado com sucesso!");

        // printamos na tela o erro, caso não consigamos salvar.
        } catch (IOException e) {

            System.out.println("Erro ao gravar o arquivo: " + e.getMessage());

        }
        
        // fechamos o teclado para limpar os dados na memória
        teclado.close();

    }

}
