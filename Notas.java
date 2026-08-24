/*Exercício 2 — Array de notas Crie um array com 5 notas de alunos (valores double). Usando  um laço, calcule e imprima: 
• A soma das notas  
• A média da turma  
• A maior e a menor nota 
 */


import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[5];
        double soma = 0;
        double maiorNota = Double.MIN_VALUE;
        double menorNota = Double.MAX_VALUE;

        // Leitura das notas
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
            soma += notas[i];

            // Verifica a maior e a menor nota
            if (notas[i] > maiorNota) {
                maiorNota = notas[i];
            }
            if (notas[i] < menorNota) {
                menorNota = notas[i];
            }
        }

        // Cálculo da média
        double media = soma / notas.length;

        // Impressão dos resultados
        System.out.println("Soma das notas: " + soma);
        System.out.println("Média da turma: " + media);
        System.out.println("Maior nota: " + maiorNota);
        System.out.println("Menor nota: " + menorNota);

        scanner.close();
    }
}