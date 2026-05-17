package Principal;

import Model.Aluno;
import Model.Endereco;
import Model.Plano;
import Service.IMCService;
import Service.ValidaCPFService;
import Service.ViaCEP;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    ViaCEP viaCEP = new ViaCEP();
    ArrayList<Aluno> alunos = new ArrayList<>();
    ValidaCPFService validaCPFService = new ValidaCPFService();

    while (true) {

        System.out.println("\n ==========ACADEMIA==========");
        System.out.println("1 - Cadastrar Aluno");
        System.out.println("2 - Lista Alunos ");
        System.out.println("0 - Sair");

        int opcao = sc.nextInt();

        sc.nextLine();

        if (opcao == 1) {
            System.out.println("Digite o nome do aluno:");
            String nome = sc.nextLine();
            System.out.println("Qual a idade do aluno:");
            int idade = sc.nextInt();
            sc.nextLine();
            System.out.println("Qual o email do aluno: ");
            String email = sc.nextLine();
            System.out.println("Digite o cpf do aluno:");
            String cpf = sc.nextLine();
            System.out.println("Digite o telefone:");
            String telefone = sc.nextLine();
            System.out.println("Digite o CEP:");
            String cep = sc.nextLine();
            System.out.println("Digite o peso:");
            double peso = sc.nextDouble();
            System.out.println("Digite o altura:");
            double altura = sc.nextDouble();

            if(validaCPFService.isCPF(cpf)==true) {
                System.out.printf("%s\n", validaCPFService.imprimeCPF(cpf));
            }
            else {
                System.out.println("Erro, cpf invalido!");

            }

            Endereco endereco = viaCEP.buscarEndereco(cep);

            double IMC = IMCService.calcularIMC(peso, altura);

            String classificacao = IMCService.classificacao(IMC);

            Aluno aluno = new Aluno(nome, idade, email, cpf, telefone, endereco,
                    peso, altura, IMC, Plano.SEMESTRAL, classificacao);

            alunos.add(aluno);

        } else if (opcao == 2) {
            System.out.println("Lista de Alunos");
            for (Aluno aluno : alunos) {
                System.out.println("segue a lista de alunos:\n" + aluno);
            }
        } else if (opcao == 0) {
            System.out.println("Saindo... ");
            break;
        }


    }
    }
}
