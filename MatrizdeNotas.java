/*Exercício 7 — Matriz de notas (turma x avaliações) Crie uma matriz double[4][3] representando 4 alunos com 3 notas cada. Usando laços aninhados: 
• Calcule e imprima a média de cada aluno.  
• Calcule e imprima a média geral da turma.  
• Identifique qual aluno teve a maior média.  
 */ 

import java.util.Scanner;

public class MatrizdeNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] notas = new double[4][3];
        double somaGeral = 0;
        double maiorMedia = Double.MIN_VALUE;
        int alunoMaiorMedia = -1;

        // Leitura das notas
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite as notas do aluno " + (i + 1) + ":");
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print("Nota " + (j + 1) + ": ");
                notas[i][j] = scanner.nextDouble();
            }
        }

        // Cálculo das médias e identificação do aluno com maior média
        for (int i = 0; i < notas.length; i++) {
            double somaAluno = 0;
            for (int j = 0; j < notas[i].length; j++) {
                somaAluno += notas[i][j];
            }
            double mediaAluno = somaAluno / notas[i].length;
            System.out.println("Média do aluno " + (i + 1) + ": " + mediaAluno);
            somaGeral += mediaAluno;

            if (mediaAluno > maiorMedia) {
                maiorMedia = mediaAluno;
                alunoMaiorMedia = i + 1; // Armazena o número do aluno (1 a 4)
            }
        }

        // Cálculo da média geral da turma
        double mediaGeral = somaGeral / notas.length;
        System.out.println("Média geral da turma: " + mediaGeral);
        System.out.println("O aluno com a maior média é o aluno " + alunoMaiorMedia + " com média de " + maiorMedia);

        scanner.close();
    }
}