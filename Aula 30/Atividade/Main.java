// IMPORTANDO RECURSOS
// Bibliotecas para ler inputs e escrever em arquivos
import java.util.Scanner;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;

// Esses imports trazem as bibliotecas usadas para ler e interpretar arquivos XML como árvore de objetos na memória
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

// Esses fazem o inverso, convertem e salvam um objeto Document (DOM) da memória de volta para um XML, String ou fluxo de saída
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

// Bibliotecas que complementam as antigas
import org.w3c.dom.Document;
import org.w3c.dom.Element;

// INICIO DO CÓDIGO
public class Main {

    // Criando o scanner para registrar a entrada
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        // Booleano para verificar se o codigo ainda está rodando, vai repetir o While abaixo até parar
        boolean executando = true;

        while (executando) {
            try {
                System.out.println("\nBEM VINDO AO SITE DA UNIVERSIDADE");
                System.out.println("\nOpção 1 - Fazer Login como Aluno");
                System.out.println("Opção 2 - Fazer Cadastro de Aluno");
                System.out.println("Opção 0 - Sair");
                System.out.println("\n Digite sua opção abaixo:");

                // Registra a opção
                String opcao = entrada.nextLine();

                // OPÇÃO 2 - CADASTRAR USUARIO
                if (opcao.equals("2")) {
                    System.out.println("CADASTRO DE ALUNO");
                    System.out.println("\nDigite seu nome: ");
                    String nome = entrada.nextLine();

                    System.out.println("Digite seu login: ");
                    String login_aluno = entrada.nextLine();

                    System.out.println("Digite sua senha: ");
                    String senha = entrada.nextLine();

                    // Verifica se nomes foram preenchidos
                    // O trim() remove todos os espaços em branco, o isEmpty é autoexplicativo
                    if (nome.trim().isEmpty() || login_aluno.trim().isEmpty() || senha.trim().isEmpty()) {
                        System.out.println("TODOS OS CAMPOS PRECISAM SER PREENCHIDOS.");
                    }
                    // Abaixo verifica se o login tem os caracteres permitidos
                    else if (!login_aluno.matches("[a-zA-Z0-9_-]+")) {
                        System.out.println("LOGIN INVÁLIDO!");
                    }
                    // Se tudo certo, registra os dados de login
                    else {
                        // monta o nome de arquivo com o login. O toLowerCase() padroniza o texto em Lowercase
                        String nomearquivo = "usuario_" + login_aluno.toLowerCase() + ".xml";

                        // Cria um novo arquivo com o nome acima
                        File arquivo = new File(nomearquivo);

                        // verifica se o arquivo ja existe
                        if (arquivo.exists()) {
                            System.out.println("Usuário já cadastrado!");
                        } else {
                            // Esse método salvarXML é criado ali embaixo
                            salvarXML(arquivo,nome,login_aluno,senha);
                            System.out.println("\nUsuário cadastrado! Arquivo criado: " + arquivo.getName());

                            // Novamente, metodo criado mais abaixo
                            exibirXML(arquivo);
                        }

                    }
                }

                // OPÇÃO 1 - FAZER LOGIN
                else if (opcao.equals("1")) {

                    System.out.println("\nLOGIN DO ALUNO");

                    System.out.print("Digite seu login: ");
                    String login_aluno = entrada.nextLine();

                    System.out.print("Digite sua senha: ");
                    String senha = entrada.nextLine();

                    // Verifica se o login foi preenchido corretamente
                    if (!login_aluno.matches("[a-zA-Z0-9_-]+")) {

                        System.out.println("\nLogin inválido!");

                    } else {
                        // Nome do arquivo
                        String nomearquivo = "usuario_" + login_aluno.toLowerCase() + ".xml";

                        File arquivo = new File(nomearquivo);

                        // Caminho de onde o Java está procurando o arquivo
                        // arquivo.getAbsolutePath procura o local absoluto (de onde o MAIN está)
                        System.out.println("\nProcurando arquivo: " + arquivo.getAbsolutePath());

                        // VALIDAÇÃO PRINCIPAL
                        // Primeiro vamos ver se o arquivo existe
                        if (!arquivo.exists() || !arquivo.isFile()) {
                            System.out.println("\nACESSO NEGADO!");

                            System.out.println("Arquivo XML não existe.");
                        } else if (!arquivo.canRead()) {
                            System.out.println("\nACESSO NEGADO!");

                            System.out.println("Arquivo XML não pode ser lido.");
                        // De resto, pode ler o arquivo
                        } else {
                            // metodo autenticarUsuario será criado mais abaixo, retorna true/false
                            boolean acesso = autenticarUsuario(arquivo,login_aluno,senha);

                            if (acesso) {
                                System.out.println("\nACESSO AUTORIZADO!");
                                System.out.println("Bem vindo ao sistema!");
                            } else {
                                System.out.println("\nACESSO NEGADO!");
                                System.out.println("Login ou senha incorretos.");
                            }
                        }
                    }
                // OPÇÃO 0 - CANCELAR
                } else if (opcao.equals("0")) {
                    System.out.println("\nEncerrando sistema.....");
                    executando = false;
                }

                // OPÇÃO INVALIDA
                else {
                    System.out.println("\nEscolha uma opção válida!");
                }
            } // CASO OCORRA QUALQUER ERRO DENTRO DO TRY
            catch (Exception erro) {
                System.out.println("\nErro " + erro.getMessage() + " durante a operação.");
            }
        }
        // Fecha o Scanner para economizar memoria
        entrada.close();
    }

    // METODOS
    // 1 - CRIAR E SALVAR XML
    public static void salvarXML(
        File arquivo, String nome, String login_aluno, String senha
    ) throws Exception {

        // Prepara a ferramenta para criar o XML
        DocumentBuilderFactory fabrica = DocumentBuilderFactory.newInstance();

        DocumentBuilder construtor = fabrica.newDocumentBuilder();

        // Cria um documento XML vazio
        Document documento = construtor.newDocument();

        // Cria a etiqueta principal
        Element usuario = documento.createElement("usuario");

        documento.appendChild(usuario);

        // Cria a etiqueta do nome
        Element elementoNome = documento.createElement("nome");

        elementoNome.setTextContent(nome);

        usuario.appendChild(elementoNome);

        // Cria a etiqueta do login
        Element elementoLogin = documento.createElement("login_aluno");

        elementoLogin.setTextContent(login_aluno);

        usuario.appendChild(elementoLogin);

        // Cria a etiqueta da senha
        Element elementoSenha = documento.createElement("senha");

        elementoSenha.setTextContent(senha);

        usuario.appendChild(elementoSenha);

        // Prepara a ferramenta que grava o XML
        TransformerFactory fabricaTransformacao = TransformerFactory.newInstance();

        Transformer transformador = fabricaTransformacao.newTransformer();

        // Organiza o XML com espaços e linhas
        transformador.setOutputProperty(OutputKeys.INDENT, "yes");

        transformador.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

        // Grava os dados no arquivo imediatamente
        transformador.transform(new DOMSource(documento), new StreamResult(arquivo));

        System.out.println("\nArquivo XML gravado com sucesso!");

    }

    // 2 - Mostrar conteudo do XML

    public static void exibirXML(File arquivo)
        throws Exception {

        System.out.println("\nCONTEUDO DO XML:");

        // Abre o arquivo para leitura
        try (BufferedReader leitor = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            // Lê cada linha do arquivo
            while ((linha = leitor.readLine()) != null) {

                // Mostra a linha no console
                System.out.println(linha);

            }
        }

        System.out.println("\nFIM DO XML");

    }

    // 3 - Autenticar usuario

    public static boolean autenticarUsuario(
        File arquivo, String loginDigitado, String senhaDigitada
    ) throws Exception {

        // Prepara a ferramenta para ler o XML
        DocumentBuilderFactory fabrica = DocumentBuilderFactory.newInstance();

        DocumentBuilder construtor = fabrica.newDocumentBuilder();

        // Abre o arquivo XML
        Document documento = construtor.parse(arquivo);

        // Organiza o documento para facilitar a leitura
        documento.getDocumentElement().normalize();

        // Recupera o login que está salvo no XML
        String loginSalvo = documento
            .getElementsByTagName("login_aluno")
            .item(0)
            .getTextContent();

        // Recupera a senha que está salva no XML
        String senhaSalva = documento
            .getElementsByTagName("senha")
            .item(0)
            .getTextContent();

        // Compara o login e a senha digitados com os dados que estão dentro do XML
        if (loginDigitado.equalsIgnoreCase(loginSalvo)
            && senhaDigitada.equals(senhaSalva)) {

            return true;

        }

        // Se os dados não conferirem, nega o acesso
        return false;

    }
}