package com.biblioteca.classes;

public class Livro {
    private String titulo;
    private String autor;
    private int anoDeLancamento;
    private boolean disponivel = true;
    private int quantidade;

    public Livro(String titulo, String autor, int anoDeLancamento, int quantidade) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoDeLancamento = anoDeLancamento;
        this.quantidade = quantidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void emprestar() {
        if(quantidade != 0){
            quantidade -= 1;
        }else{
        }
        if(quantidade == 0){
            disponivel = false;
        }
    }

    public void devolver() {
        disponivel = true;
        quantidade += 1;
    }

    @Override
    public String toString() {
        String status = this.disponivel ? "Disponivel para leitura" : "Ja esta emprestado";
        return  "| titulo: " + titulo +
                "| autor: " + autor +
                "| anoDeLancamento: " + anoDeLancamento +
                "| Status: " + status;
    }
}

