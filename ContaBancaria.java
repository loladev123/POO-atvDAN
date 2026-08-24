/*  Exercício 3 — Classe ContaBancaria Crie a classe ContaBancaria com: titular,
numeroConta (Strings) e saldo (Double).
• Construtor carregado que recebe titular e numeroConta, mas sempre inicia o saldo
em 0.0 (não recebe saldo como parâmetro).
• Crie os métodos depositar(Double valor) e sacar(Double valor) (o saque
não pode deixar o saldo negativo — exiba uma mensagem de erro se isso acontecer).
• Sobrescreva o toString().
• Na Main, crie uma conta, faça alguns depósitos e saques, e imprima o resultado final. */

public class ContaBancaria {
    private String titular;
    private String numeroConta;
    private Double saldo;

    // Construtor carregado
    public ContaBancaria(String titular, String numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0; // saldo inicia em 0.0
    }

    // Método para depositar
    public void depositar(Double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    // Método para sacar
    public void sacar(Double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso.");
        } else if (valor > 0 && saldo < valor) {
            System.out.println("Erro: Saldo insuficiente para o saque de R$" + valor + ".");
        } else {
            System.out.println("Valor de saque inválido.");
        }
    }

public void mostrarSaldo() {
        System.out.println("Saldo atual: R$" + saldo);
    }

    // Sobrescrevendo o método toString()
    @Override
    public String toString() {
        return "ContaBancaria{" +
                "titular='" + titular + '\'' +
                ", numeroConta='" + numeroConta + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}