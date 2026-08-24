/*Exercício 5 — Classe Livro + Biblioteca
• Crie a classe Livro com titulo, autor, anoPublicacao (Integer) e disponivel
(boolean, iniciando sempre como true no construtor).

• Crie a classe Biblioteca que possui uma lista (ArrayList<Livro>) de livros.
• Implemente na Biblioteca os métodos: adicionarLivro(Livro l),
emprestarLivro(String titulo) (muda disponivel para false) e
listarDisponiveis() (imprime só os livros com disponivel == true).
• Na Main, monte uma pequena biblioteca com pelo menos 4 livros e teste os empréstimos. */

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Adicionando livros à biblioteca
        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954);
        Livro livro2 = new Livro("1984", "George Orwell", 1949);
        Livro livro3 = new Livro("A Revolução dos Bichos", "George Orwell", 1945);
        Livro livro4 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943);

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);
        biblioteca.adicionarLivro(livro4);

        // Listando livros disponíveis
        biblioteca.listarDisponiveis();

        // Emprestando um livro
        biblioteca.emprestarLivro("1984");

        // Listando livros disponíveis após o empréstimo
        biblioteca.listarDisponiveis();

        // Tentando emprestar o mesmo livro novamente
        biblioteca.emprestarLivro("1984");

        // Emprestando outro livro
        biblioteca.emprestarLivro("O Pequeno Príncipe");

        // Listando livros disponíveis após os empréstimos
        biblioteca.listarDisponiveis();
    }
}