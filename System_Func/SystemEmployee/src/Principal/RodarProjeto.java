package Principal;

import SubClass.CLT;
import SubClass.Estagiario;
import SubClass.PJ;

import java.util.Scanner;

public class RodarProjeto {

    Scanner input = new Scanner(System.in);


    public void apresentarProjeto(){
        System.out.println("===== Sistema de Funcionario =====");
        System.out.println("Seja Bem Vindo ao nosso sistema");
        System.out.println(" ");
    }

    public void projeto(){

        System.out.println("Escolha sua formação na area de trabalho");
        System.out.println("1 - CLT |   2 - PJ |   3 - Estagiario");
        System.out.println("Digite sua formação: ");
        String opcao = input.nextLine();

        if(opcao.equalsIgnoreCase("1")){

            System.out.print("Digite o seu nome: ");
            String nome = input.nextLine();

            System.out.print("Digite a sua idade: ");
            int idade = input.nextInt();

            System.out.print("Digite a quantidade de horas que voce trabalha mensalmente: ");
            int horasTrabalhadas = input.nextInt();

            System.out.print("Quantos reais voce ganha por hora: ");
            double salarioPorHora = input.nextDouble();

            System.out.println("------------------------------------");

            var clt = new CLT(nome, idade, horasTrabalhadas, salarioPorHora);

            clt.calcularSalario();
            clt.apresentarFuncionario();

        }
        else if(opcao.equalsIgnoreCase("2")){

            System.out.print("Digite o seu nome: ");
            String nome = input.nextLine();

            System.out.print("Digite a sua idade: ");
            int idade = input.nextInt();

            System.out.print("Digite a quantidade de horas que voce trabalha mensalmente: ");
            int horasTrabalhadas = input.nextInt();

            System.out.print("Quantos reais voce ganha por hora: ");
            double salarioPorHora = input.nextDouble();

            System.out.println("------------------------------------");

            var pj = new PJ(nome, idade, horasTrabalhadas, salarioPorHora);

            pj.calcularSalario();
            pj.apresentarFuncionario();

        }
        else if(opcao.equalsIgnoreCase("3")){

            System.out.print("Digite o seu nome: ");
            String nome = input.nextLine();

            System.out.print("Digite a sua idade: ");
            int idade = input.nextInt();

            System.out.print("Digite a quantidade de horas que voce trabalha mensalmente: ");
            int horasTrabalhadas = input.nextInt();

            System.out.print("Quantos reais voce ganha por hora: ");
            double salarioPorHora = input.nextDouble();

            System.out.println("------------------------------------");

            var estagiario = new Estagiario(nome, idade, horasTrabalhadas,  salarioPorHora);

            estagiario.calcularSalario();
            estagiario.apresentarFuncionario();


        }
    }
}
