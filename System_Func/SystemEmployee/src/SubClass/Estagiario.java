package SubClass;

import Class.Funcionario;
import Interface.Salario;

public class Estagiario extends Funcionario implements Salario {

    public Estagiario(String nome, int idade, int horasTrabalhadas, double salarioPorHora) {
        this.nome = nome;
        this.idade = idade;
        this.horasTrabalhadas = horasTrabalhadas;
        this.salarioPorHora = salarioPorHora;

    }

    //Interface apresentar funcionario CLT
    @Override
    public void apresentarFuncionario() {
        System.out.println("Cargo: Estagiario");
        super.apresentarFuncionario();
        System.out.println("Salario Mensal: R$" + calcularSalario());
        double salarioAnual = calcularSalario() * 13;
        System.out.println("Salario Anual: R$" + salarioAnual);
    }
}
