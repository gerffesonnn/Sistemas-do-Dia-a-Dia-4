package Exercício_8_Sistema_de_Passagens_Aéreas;

import java.util.Scanner;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE PASSAGENS AÉREAS ===");

        System.out.print("Nome do Passageiro: ");
        String nome = sc.nextLine();

        System.out.print("Número do Voo: ");
        String voo = sc.nextLine();

        System.out.print("Preço Original: R$ ");
        double preco = sc.nextDouble();

        int opcao;

        do {
            System.out.println("\n1 - Classe Econômica");
            System.out.println("2 - Classe Executiva");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
        } while (opcao != 1 && opcao != 2);

        Passagem passagem;

        if (opcao == 1) {

            System.out.print("Deseja despachar mala? (true/false): ");
            boolean mala = sc.nextBoolean();

            passagem = new ClasseEconomica(
                    nome,
                    voo,
                    preco,
                    mala);

        } else {

            passagem = new ClasseExecutiva(
                    nome,
                    voo,
                    preco);
        }

        System.out.println("\n=== BILHETE DE EMBARQUE ===");
        System.out.println(passagem);

        sc.close();
    }
}