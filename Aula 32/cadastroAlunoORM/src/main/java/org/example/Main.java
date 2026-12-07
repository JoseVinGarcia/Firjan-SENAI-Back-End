/*ORM é o método, a técnica de fazer a ligação entre os objetos Java e as tabelas do banco.
Hibernate é o funcionário que executa esse trabalho para nós.
JPA é o conjunto de regras que orienta como esse trabalho deve ser feito.*/

package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = teclado.nextLine();

        System.out.print("Digite o e-mail do aluno: ");
        String email = teclado.nextLine();

        // 1. Criando a conexão com a unidade de persistência
        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("cadastro-alunos");

        // 2. Criando o gerenciador de entidades
        EntityManager manager = factory.createEntityManager();

        try {
            // 3. Iniciando a transação
            manager.getTransaction().begin();

            // 4. Criando um objeto da classe Aluno
            Aluno aluno = new Aluno(nome, email);

            // 5. Salvando o aluno no banco de dados
            manager.persist(aluno);

            // 6. Confirmando a gravação
            manager.getTransaction().commit();

            System.out.println("Aluno cadastrado com sucesso!");
            System.out.println("ID: " + aluno.getId());

            // 7. Buscando o aluno pelo ID
            Aluno encontrado =
                    manager.find(Aluno.class, aluno.getId());

            System.out.println("Nome: " + encontrado.getNome());
            System.out.println("Email: " + encontrado.getEmail());

        } catch (Exception e) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }

            e.printStackTrace();

        } finally {
            manager.close();
            factory.close();
            teclado.close();
        }
    }
}
