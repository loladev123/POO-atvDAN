/*Exercício 8 — Validação com do-while Usando um laço do-while, peça ao usuário que  digite uma idade. Enquanto o valor digitado for negativo ou maior que 120, exiba uma mensagem  de erro e peça novamente. Quando o valor for válido, exiba "Idade cadastrada com sucesso!".  */

import java.util.Scanner;

public class idade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idade;

        do {
            System.out.print("Digite a idade: ");
            idade = scanner.nextInt();

            if (idade < 0 || idade > 120) {
                System.out.println("Idade inválida! Por favor, digite uma idade entre 0 e 120.");
            }
        } while (idade < 0 || idade > 120);

        System.out.println("Idade cadastrada com sucesso!");
        scanner.close();
    }
}   