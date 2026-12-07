
import java.util.Scanner;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class Main {

    // Ferramenta para receber os dados digitados
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        // Controla se o programa continua funcionando
        boolean executando = true;

        // Repete o menu até escolher sair
        while (executando) {

            try {

                System.out.println("\n================================");
                System.out.println("      SISTEMA DE USUARIOS");
                System.out.println("================================");

                System.out.println("1 - Fazer login");
                System.out.println("2 - Cadastrar novo usuario");
                System.out.println("0 - Sair");

                System.out.print("\nEscolha uma opcao: ");

                // Recebe a opção escolhida
                String opcao = entrada.nextLine();

                // =====================================
                // OPÇÃO 2 - CADASTRAR USUÁRIO
                // =====================================

                if (opcao.equals("2")) {

                    System.out.println("\n--- CADASTRO DE USUARIO ---");

                    System.out.print("Digite seu nome: ");
                    String nome = entrada.nextLine();

                    System.out.print("Digite seu login: ");
                    String login = entrada.nextLine();

                    System.out.print("Digite sua senha: ");
                    String senha = entrada.nextLine();

                    // Verifica se os campos foram preenchidos
                    if (nome.trim().isEmpty() ||
                        login.trim().isEmpty() ||
                        senha.trim().isEmpty()) {

                        System.out.println(
                            "\nTodos os campos devem ser preenchidos!"
                        );

                    }

                    // Verifica se o login possui caracteres permitidos
                    else if (!login.matches("[a-zA-Z0-9_-]+")) {

                        System.out.println(
                            "\nLogin invalido!"
                        );

                    }

                    else {

                        // Monta o nome do arquivo usando o login
                        String nomeArquivo =
                            "usuario_" + login.toLowerCase() + ".xml";

                        // Cria uma referência ao arquivo
                        File arquivo = new File(nomeArquivo);

                        // Verifica se já existe um cadastro
                        if (arquivo.exists()) {

                            System.out.println(
                                "\nEsse usuario ja esta cadastrado!"
                            );

                        }

                        else {

                            // Grava os dados no arquivo XML
                            salvarXML(arquivo, nome, login, senha);

                            System.out.println(
                                "\nCADASTRO REALIZADO COM SUCESSO!"
                            );

                            System.out.println(
                                "Arquivo criado: " + arquivo.getName()
                            );

                            // Mostra o conteúdo do XML
                            exibirXML(arquivo);

                        }
                    }

                }

                // =====================================
                // OPÇÃO 1 - FAZER LOGIN
                // =====================================

                else if (opcao.equals("1")) {

                    System.out.println("\n--- LOGIN DO USUARIO ---");

                    System.out.print("Digite seu login: ");
                    String login = entrada.nextLine();

                    System.out.print("Digite sua senha: ");
                    String senha = entrada.nextLine();

                    // Verifica se o login foi preenchido corretamente
                    if (!login.matches("[a-zA-Z0-9_-]+")) {

                        System.out.println(
                            "\nLogin invalido!"
                        );

                    }

                    else {

                        // Monta o nome do XML correspondente ao login
                        String nomeArquivo =
                            "usuario_" + login.toLowerCase() + ".xml";

                        // Localiza o arquivo na pasta do programa
                        File arquivo = new File(nomeArquivo);

                        // Mostra onde o Java está procurando o arquivo
                        System.out.println(
                            "\nProcurando arquivo: "
                            + arquivo.getAbsolutePath()
                        );

                        // =====================================
                        // VALIDAÇÃO PRINCIPAL
                        // =====================================

                        // Primeiro verifica se o arquivo existe
                        if (!arquivo.exists() || !arquivo.isFile()) {

                            // Se não existir, não permite o acesso
                            System.out.println("\nACESSO NEGADO!");

                            System.out.println(
                                "Usuario nao encontrado!"
                            );

                            System.out.println(
                                "O arquivo XML deste usuario nao existe."
                            );

                        }

                        // Verifica se o arquivo pode ser lido
                        else if (!arquivo.canRead()) {

                            System.out.println("\nACESSO NEGADO!");

                            System.out.println(
                                "Nao foi possivel ler o arquivo XML."
                            );

                        }

                        else {

                            // Somente agora tenta conferir os dados
                            boolean acesso = autenticarUsuario(
                                arquivo, login, senha
                            );

                            if (acesso) {

                                System.out.println("\n================================");
                                System.out.println("       ACESSO AUTORIZADO");
                                System.out.println("================================");

                                System.out.println(
                                    "Login e senha conferem!"
                                );

                                System.out.println(
                                    "Bem-vindo ao sistema!"
                                );

                            }

                            else {

                                System.out.println("\n================================");
                                System.out.println("         ACESSO NEGADO");
                                System.out.println("================================");

                                System.out.println(
                                    "Login ou senha incorretos!"
                                );

                            }
                        }
                    }
                }

                // =====================================
                // OPÇÃO 0 - ENCERRAR
                // =====================================

                else if (opcao.equals("0")) {

                    System.out.println(
                        "\nEncerrando o sistema..."
                    );

                    executando = false;

                }

                // =====================================
                // OPÇÃO INVÁLIDA
                // =====================================

                else {

                    System.out.println(
                        "\nOpcao invalida! Escolha 1, 2 ou 0."
                    );

                }

            }

            catch (Exception erro) {

                // Mostra qualquer erro que acontecer
                System.out.println(
                    "\nErro durante a operacao: "
                    + erro.getMessage()
                );

            }
        }

        // Fecha o Scanner quando o programa terminar
        entrada.close();
    }

    // =============================================
    // MÉTODO 1 - CRIAR E SALVAR O XML
    // =============================================

    public static void salvarXML(
        File arquivo, String nome, String login, String senha
    ) throws Exception {

        // Prepara a ferramenta para criar o XML
        DocumentBuilderFactory fabrica =
            DocumentBuilderFactory.newInstance();

        DocumentBuilder construtor =
            fabrica.newDocumentBuilder();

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
        Element elementoLogin = documento.createElement("login");

        elementoLogin.setTextContent(login);

        usuario.appendChild(elementoLogin);

        // Cria a etiqueta da senha
        Element elementoSenha = documento.createElement("senha");

        elementoSenha.setTextContent(senha);

        usuario.appendChild(elementoSenha);

        // Prepara a ferramenta que grava o XML
        TransformerFactory fabricaTransformacao =
            TransformerFactory.newInstance();

        Transformer transformador =
            fabricaTransformacao.newTransformer();

        // Organiza o XML com espaços e linhas
        transformador.setOutputProperty(
            OutputKeys.INDENT, "yes"
        );

        transformador.setOutputProperty(
            OutputKeys.ENCODING, "UTF-8"
        );

        // Grava os dados no arquivo imediatamente
        transformador.transform(
            new DOMSource(documento),
            new StreamResult(arquivo)
        );

        System.out.println(
            "\nArquivo XML gravado com sucesso!"
        );

    }

    // =============================================
    // MÉTODO 2 - MOSTRAR O CONTEÚDO DO XML
    // =============================================

    public static void exibirXML(File arquivo)
        throws Exception {

        System.out.println("\n--- CONTEUDO DO XML ---");

        // Abre o arquivo para leitura
        try (BufferedReader leitor =
            new BufferedReader(new FileReader(arquivo))) {

            String linha;

            // Lê cada linha do arquivo
            while ((linha = leitor.readLine()) != null) {

                // Mostra a linha no console
                System.out.println(linha);

            }
        }

        System.out.println("--- FIM DO XML ---");

    }

    // =============================================
    // MÉTODO 3 - AUTENTICAR USUÁRIO
    // =============================================

    public static boolean autenticarUsuario(
        File arquivo, String loginDigitado, String senhaDigitada
    ) throws Exception {

        // Prepara a ferramenta para ler o XML
        DocumentBuilderFactory fabrica =
            DocumentBuilderFactory.newInstance();

        DocumentBuilder construtor =
            fabrica.newDocumentBuilder();

        // Abre o arquivo XML
        Document documento = construtor.parse(arquivo);

        // Organiza o documento para facilitar a leitura
        documento.getDocumentElement().normalize();

        // Recupera o login que está salvo no XML
        String loginSalvo = documento
            .getElementsByTagName("login")
            .item(0)
            .getTextContent();

        // Recupera a senha que está salva no XML
        String senhaSalva = documento
            .getElementsByTagName("senha")
            .item(0)
            .getTextContent();

        // Compara o login e a senha digitados
        // com os dados que estão dentro do XML
        if (loginDigitado.equalsIgnoreCase(loginSalvo)
            && senhaDigitada.equals(senhaSalva)) {

            return true;

        }

        // Se os dados não conferirem, nega o acesso
        return false;

    }
}
