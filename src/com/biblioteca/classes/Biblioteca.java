package com.biblioteca.classes;

import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livrosCadastrados;
    private ArrayList<Usuario> usuariosCadastrados;

    public Biblioteca() {
        this.livrosCadastrados = new ArrayList<>();
        this.usuariosCadastrados = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro){
        livrosCadastrados.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario){
        if(usuariosCadastrados.contains(usuario)){
            System.out.println("Usuario ja cadastrado!");
            return;
        }
        usuariosCadastrados.add(usuario);
        usuario.setCadastrado(true);
        System.out.println("Voce se cadastrou na biblioteca");
    }

    public void buscarPorTitulo(String titulo){
        for(Livro livro : livrosCadastrados){
            if (titulo.equalsIgnoreCase(livro.getTitulo())){
                System.out.println(livro);
            }else{
                System.out.println("Este livro nao existe na biblioteca");
            }
        }

    }

    public void listarLivrosCadastrados(){
        System.out.println("Livros cadastrados:");
        for(Livro livro : livrosCadastrados){
            System.out.println(livro);
        }
    }

    public void listarUsuariosCadastrados(){
        System.out.println("Usuarios cadastrados: ");
        for(Usuario usuario : usuariosCadastrados){
            System.out.println(usuario);
        }
    }
}
