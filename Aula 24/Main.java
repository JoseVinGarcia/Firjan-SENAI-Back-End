import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        ArrayList<String> alunos = new ArrayList<>();

        String resposta;

        do {

            System.out.println("Digite o nome do aluno:");
            String nome = teclado.nextLine();

            System.out.println("Digite a idade do aluno:");
            String idade = teclado.nextLine();

            String aluno = "    <aluno>\n" +
                           "        <nome>" + nome + "</nome>\n" +
                           "        <idade>" + idade + "</idade>\n" +
                           "    </aluno>";

            alunos.add(aluno);

            System.out.println("Deseja cadastrar outro aluno? (S/N)");
            resposta = teclado.nextLine();

        } while (resposta.equalsIgnoreCase("S"));

        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                     "<alunos>\n";

        for (String aluno : alunos) {
            xml += aluno + "\n";
        }

        xml += "</alunos>";

        try {

            FileWriter arquivo = new FileWriter("alunos.xml");

            arquivo.write(xml);

            arquivo.close();

            System.out.println("Alunos gravados no arquivo XML com sucesso!");

        } catch (IOException e) {

            System.out.println("Erro ao gravar o arquivo: " + e.getMessage());

        }

        teclado.close();
    }
}
