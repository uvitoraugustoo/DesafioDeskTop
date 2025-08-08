import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Olá, Seja Bem vindo, VitBank!!");

        System.out.println("Digite o numero da sua conta");
        int numeroCont = sc.nextInt();

        System.out.println("Digite seu nome: ");

        String nome = sc.nextLine();

        System.out.println("Digite seu saldo inicial: ");
        int saldo = sc.nextInt();

        System.out.println("Você deseja realizar um deposito? ");
        sc.next();
        String confirmacao = sc.next();

        if (Objects.equals(confirmacao, "sim")) {
            System.out.println("Digite o numero da conta: ");
            int numeroProcurado = sc.nextInt();

            int numeroConta = 0;
            if (numeroProcurado == numeroConta) {
                System.out.println("Digite o valor do depósito: ");
                int deposito = sc.nextInt();

                saldo = saldo - deposito;

                System.out.println("Deposito realizado com sucesso!!!");
                System.out.println(nome + ", O seu saldo bancario é: " + saldo);
            }
        }
        System.out.println("Você deseja realizar um saque?");
        confirmacao = sc.next();

        if (Objects.equals(confirmacao, "sim")) {
            System.out.println("Digite o numero da conta: ");
            int numeroProcurado = sc.nextInt();

            if (numeroProcurado != numeroCont) {
                System.out.println("Digite o valor do saque: ");
                int saque = sc.nextInt();
                if (saque < saldo) {
                    saldo = saldo + saque;
                    System.out.println("Seu saque foi realizado!!");
                }
                System.out.println(nome + ", O seu saldo bancario é: " + saque+saldo);
            }
        }
        int numeroCont1 = numeroCont;
    }

}