/**
 * Exercício 4 — Classe Funcionario (aprimorada) A partir da classe Funcionario já usada
em sala:
• Adicione um método aumentarSalario(Double percentual) que aumenta o
salário em uma porcentagem.
• Adicione um método boolean ganhaMais(Funcionario outro) que compara o
salário do objeto atual com o de outro funcionário e retorna true se ganhar mais.
• Teste os dois métodos na Main com pelo menos 2 funcionários.
 */


public class Funcionario {

    private String nome;
    private Double salario;

    public Funcionario(String nome, Double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public void aumentarSalario(Double percentual) {
        if (percentual > 0) {
            this.salario += this.salario * (percentual / 100);
        }
    }

    public boolean ganhaMais(Funcionario outro) {
        return this.salario > outro.getSalario();
    }
    
}
