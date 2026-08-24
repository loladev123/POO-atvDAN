package ProjetoClasses;

public class main {

    public static void main(String[] args) {

        Funcionario func1 = new Funcionario();

        func1.nome = "Kim";
        func1.cargo = "Prof";
        func1.matricula = "03255";
        func1.salario = 8500.00;

        System.out.println(func1.toString());

        Funcionario func2 = new Funcionario();

        func2.nome = "Joanet";
        func2.cargo = "Dançarina";
        func2.matricula = "80028922";
        func2.salario = 10000.00;

        System.out.println(func2.toString());
    }
}