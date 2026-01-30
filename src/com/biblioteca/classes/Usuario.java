package com.biblioteca.classes;
import java.util.ArrayList;

public class Usuario {
    private String nome;
    private ArrayList<Livro> listaDeLivros;
    private boolean cadastrado;

    public Usuario(String nome) {
        this.nome = nome;
        this.listaDeLivros = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public boolean isCadastrado() {
        return cadastrado;
    }

    public void setCadastrado(boolean cadastrado) {
        this.cadastrado = cadastrado;
    }

    public void adicionarLivro(Livro livro){
        if(!cadastrado){
            System.out.println("ERRO: Voce ainda nao possui um cadastro na biblioteca");
            return;
        }
        if(listaDeLivros.size() >=3){
            System.out.println("Voce ja tem 3 livros emprestados!");
            return;
        }
        if (!livro.isDisponivel()){
            System.out.println("O livro "+ livro.getTitulo()+ " ja esta emprestado");
            return;
        }

        boolean jaPossui = false;
        for(Livro l : listaDeLivros) {
            if (l.getTitulo().equalsIgnoreCase(livro.getTitulo())) {
                jaPossui = true;
                break;
            }
        }
        if(jaPossui){
            System.out.println("Voce ja possui esse livro");
            return;
        }

        listaDeLivros.add(livro);
        livro.emprestar();
        System.out.println("Livro " + livro.getTitulo() + " emprestado com sucesso!");

    }

    public void retirarLivro(Livro livro){
        if(!cadastrado){
            System.out.println("ERRO: Voce ainda nao possui um cadastro na biblioteca");
            return;
        }
        boolean removeu = listaDeLivros.remove(livro);

        if(removeu){
            livro.devolver();
            System.out.println("Livro " + livro.getTitulo() + " foi devolvido com sucesso!");
        }else{
            System.out.println("ERRO: Voce nao possui o livro " + livro.getTitulo() + " para devolver");
        }
    }

    public void mostrarLista(){
        if(listaDeLivros.size() != 0){
            System.out.println("Exibindo lista de livros de "+ getNome());
            for (Livro livro : listaDeLivros) {
                System.out.println(livro);
            }
        }else{
            System.out.println("Sua lista esta vazia");
        }
    }

    @Override
    public String toString() {
        return "nome = " + nome;
    }
}
