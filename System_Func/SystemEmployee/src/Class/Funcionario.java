package Class;

import Interface.Salario;

public class Funcionario implements Salario {

    //Attribute
    protected String nome;
    protected int idade;
    protected int horasTrabalhadas;
    protected double salarioPorHora;

    //Methods Get and Set

    //Nome
    public String getNome() {
        return nome;
    }

    //Idade
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Horas trabalhadas
    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }


    // Salario por hora
    public double getSalarioPorHora() {
        return salarioPorHora;
    }

    //Method apresentação
    public void apresentarFuncionario(){
        System.out.println("Nome: " + this.getNome());
        System.out.println("Idade: " + this.getIdade());
        System.out.println("Horas Trabalhadas : " + this.getHorasTrabalhadas());
    }

    // Interface de calcular salario
    @Override
    public double calcularSalario() {
        double calculoSalario = salarioPorHora * horasTrabalhadas;

        return calculoSalario;
    }
}
