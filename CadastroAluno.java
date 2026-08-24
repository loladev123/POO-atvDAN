import java.util.Scanner;

public class CadastroAluno {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Aluno[] alunos = new Aluno[5];

        double somaMediaFinal = 0;
        int quantidadeAprovados = 0;

        for (int i = 0; i < alunos.length; i++) {

            System.out.println("\nDigite os dados do aluno " + (i + 1) + ":");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            System.out.print("Média final: ");
            double mediaFinal = scanner.nextDouble();

            scanner.nextLine();

            alunos[i] = new Aluno(nome, idade, mediaFinal);
        }

        System.out.println("\n=== LISTA COMPLETA DE ALUNOS ===");

        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }

        for (Aluno aluno : alunos) {
            somaMediaFinal += aluno.getMediaFinal();

            if (aluno.getMediaFinal() >= 7.0) {
                quantidadeAprovados++;
            }
        }

        double mediaGeralTurma = somaMediaFinal / alunos.length;

        System.out.println("\nMédia geral da turma: " + mediaGeralTurma);
        System.out.println("Quantidade de alunos aprovados: " + quantidadeAprovados);

        scanner.close();
    }
}