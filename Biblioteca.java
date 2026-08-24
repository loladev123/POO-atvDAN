/*Exercício 5 — Classe Livro + Biblioteca
• Crie a classe Livro com titulo, autor, anoPublicacao (Integer) e disponivel
(boolean, iniciando sempre como true no construtor).

• Crie a classe Biblioteca que possui uma lista (ArrayList<Livro>) de livros.
• Implemente na Biblioteca os métodos: adicionarLivro(Livro l),
emprestarLivro(String titulo) (muda disponivel para false) e
listarDisponiveis() (imprime só os livros com disponivel == true).
• Na Main, monte uma pequena biblioteca com pelo menos 4 livros e teste os empréstimos. */

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;

    public Biblioteca() {
        this.livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void emprestarLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                if (livro.isDisponivel()) {
                    livro.setDisponivel(false);
                    System.out.println("Livro '" + titulo + "' emprestado com sucesso!");
                } else {
                    System.out.println("Livro '" + titulo + "' não está disponível para empréstimo.");
                }
                return;
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado na biblioteca.");
    }

    public void listarDisponiveis() {
        System.out.println("Livros disponíveis:");
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println("- " + livro.getTitulo() + " por " + livro.getAutor() + " (" + livro.getAnoPublicacao() + ")");
            }
        }
    }
}