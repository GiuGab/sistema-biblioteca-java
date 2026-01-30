package com.biblioteca;

import com.biblioteca.classes.Biblioteca;
import com.biblioteca.classes.Livro;
import com.biblioteca.classes.Usuario;

public class Main {
    public static void main(String[] args) {
        // 1. INSTANCIANDO A BIBLIOTECA
        Biblioteca biblioteca = new Biblioteca();

        // 2. CRIANDO ALGUNS LIVROS PARA O ACERVO
        Livro livro1 = new Livro("Java: Como Programar", "Deitel", 2017, 2);
        Livro livro2 = new Livro("Clean Code", "Robert Martin", 2008, 1);
        Livro livro3 = new Livro("O Hobbit", "Tolkien", 1937, 5);
        Livro livro4 = new Livro("Design Patterns", "GoF", 1994, 3);

        // Cadastrando livros na biblioteca
        biblioteca.cadastrarLivro(livro1);
        biblioteca.cadastrarLivro(livro2);
        biblioteca.cadastrarLivro(livro3);
        biblioteca.cadastrarLivro(livro4);

        // 3. CRIANDO UM USUÁRIO
        Usuario usuario = new Usuario("Gabriel");

        System.out.println("--- TESTE 1: TENTAR EMPRESTAR SEM CADASTRO ---");
        usuario.adicionarLivro(livro1);

        System.out.println("\n--- TESTE 2: CADASTRAR USUÁRIO E EMPRESTAR ---");
        biblioteca.cadastrarUsuario(usuario);
        usuario.adicionarLivro(livro1);
        usuario.adicionarLivro(livro2);

        System.out.println("\n--- TESTE 3: TENTAR PEGAR O MESMO LIVRO (DUPLICATA) ---");
        usuario.adicionarLivro(livro1);

        System.out.println("\n--- TESTE 4: VALIDANDO LIMITE DE 3 LIVROS ---");
        usuario.adicionarLivro(livro3);
        usuario.adicionarLivro(livro4);

        System.out.println("\n--- TESTE 5: LISTAR LIVROS DO USUÁRIO ---");
        usuario.mostrarLista();

        System.out.println("\n--- TESTE 6: DEVOLUÇÃO ---");
        usuario.retirarLivro(livro1);

        System.out.println("\n--- ESTADO FINAL DA LISTA ---");
        usuario.mostrarLista();
    }
}