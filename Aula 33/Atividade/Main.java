// Main.java
package org.example;

public class Main{
    public static void main(String[] args){
        // Criamos um repositório
        AlunoRepository repositorio = new AlunoRepository();

        // Criamos um novo AlunoService e damos a ele o Repositorio criado (A injeção ocorre aqui)
        AlunoService service = new AlunoService(repositorio);

        // Cadastro efetivo
        service.cadastrar("Maria");
    }
}
