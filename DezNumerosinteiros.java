/*Exercício 4 — Números pares em um array Crie um array com 10 números inteiros (pode ser  fixo ou gerado aleatoriamente). Percorra o array e imprima apenas os números pares, usando  continue para pular os ímpares. 
 */

import java.util.Random;

public class DezNumerosinteiros {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        Random random = new Random();

        // Preenchendo o array com números aleatórios
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100); // Números aleatórios entre 0 e 99
        }

        System.out.println("Números pares no array:");
        for (int numero : numeros) {
            if (numero % 2 != 0) {
                continue; // Pula os números ímpares
            }
            System.out.println(numero);
        }
    }
}