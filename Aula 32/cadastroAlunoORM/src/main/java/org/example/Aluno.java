
package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;

    // Construtor vazio exigido pelo JPA
    public Aluno() {
    }

    // Construtor para cadastrar um aluno
    public Aluno(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    // Método para recuperar o ID
    public Long getId() {
        return id;
    }

    // Método para recuperar o nome
    public String getNome() {
        return nome;
    }

    // Método para alterar o nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método para recuperar o email
    public String getEmail() {
        return email;
    }

    // Método para alterar o email
    public void setEmail(String email) {
        this.email = email;
    }
}
