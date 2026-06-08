package Exercício_7_Sistema_de_Contas_de_Usuário;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== STREAMING ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        int opcao;

        do {
            System.out.println("\n1 - Plano Padrão");
            System.out.println("2 - Plano Premium");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
        } while (opcao != 1 && opcao != 2);

        ContaStreaming conta;

        if (opcao == 1) {
            conta = new PlanoPadrao(nome, email);
        } else {
            conta = new PlanoPremium(nome, email);
        }

        System.out.println("\n=== RECIBO ===");
        System.out.println(conta);

        sc.close();
    }
}