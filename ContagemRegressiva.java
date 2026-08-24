/*Exercício 3 — Contagem regressiva Usando um laço while, imprima uma contagem regressiva  de 10 até 1, e depois imprima "Fim!". 
 */

import java.util.Scanner;

public class ContagemRegressiva {
    public static void main(String[] args) {
        int contador = 10;

        while (contador >= 1) {
            System.out.println(contador);
            contador--;
        }

        System.out.println("Fim!");
    }
}