import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

// Classe principal: representa uma pessoa
class Pessoa {

    String nome;
    String idade;

}

// Classe Aluno herda os dados da classe Pessoa
class Aluno extends Pessoa {

    // Método que transforma os dados do aluno em XML
    String gerarXML() {

        return "    <aluno>\n" +
               "        <nome>" + nome + "</nome>\n" +
               "        <idade>" + idade + "</idade>\n" +
               "    </aluno>";

    }

}

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Lista que armazenará os objetos Aluno
        ArrayList<Aluno> alunos = new ArrayList<>();

        String resposta;

        do {

            // Criando um objeto da classe Aluno
            Aluno aluno = new Aluno();

            System.out.println("Digite o nome do aluno:");
            aluno.nome = teclado.nextLine();

            System.out.println("Digite a idade do aluno:");
            aluno.idade = teclado.nextLine();

            // Adicionando o objeto à lista
            alunos.add(aluno);

            System.out.println("Deseja cadastrar outro aluno? (S/N)");
            resposta = teclado.nextLine();

        } while (resposta.equalsIgnoreCase("S"));

        // Iniciando a estrutura do arquivo XML
        String xml = "<?xml version=\\\"1.0\\\" encoding=\\\"UTF-8\\\"?>\n" +
                     "<alunos>\n";

        // Percorrendo a lista e gerando o XML de cada aluno
        for (Aluno aluno : alunos) {

            xml += aluno.gerarXML() + "\n";

        }

        // Fechando a estrutura XML
        xml += "</alunos>";

        try {

            // Criando o arquivo XML
            FileWriter arquivo = new FileWriter("alunos_turma.xml");

            // Gravando o conteúdo no arquivo
            arquivo.write(xml);

            arquivo.close();

            System.out.println("Arquivo XML gerado com sucesso!");

        } catch (IOException e) {

            System.out.println("Erro ao gravar o arquivo: " + e.getMessage());

        }

        teclado.close();

    }

}
