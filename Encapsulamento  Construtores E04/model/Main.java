package model;

import model.Pessoa;
import model.Conta;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<Conta>();

        while(true) {
            System.out.println("\n--- Banco ---");
            System.out.println("1. Criar uma nova conta");
            System.out.println("2. Exibir extrato de uma conta");
            System.out.println("3. Sacar um valor de uma conta");
            System.out.println("4. Depositar um valor em uma conta");
            System.out.println("5. Transferir valores de uma conta para outra");
            System.out.println("Digite a opcao desejada: ");
            int opcao = scan.nextInt();
            scan.nextLine();

            if(opcao == 1) {
                System.out.println("Digite o nome do titular: ");
                String nome = scan.nextLine();
                System.out.println("Digite o CPF do titular: ");
                String cpf = scan.nextLine();
                Pessoa titular = new Pessoa(nome, cpf);

                System.out.println("Digite o numero da conta: ");
                String numero = scan.nextLine();
                System.out.println("Digite o numero do banco: ");
                int banco = scan.nextInt();
                scan.nextLine();

                Conta novaConta = new Conta(numero, banco, titular);
                contas.add(novaConta);
                System.out.println("Conta criada com sucesso!");

            } else if(opcao == 2) {
                System.out.println("Digite o numero da conta: ");
                String numero = scan.nextLine();

                Conta conta = null;
                for(Conta c : contas) {
                    if(c.getNumero().equals(numero)) conta = c;
                }

                if(conta == null) {
                    System.out.println("Conta nao encontrada!");
                } else {
                    System.out.println("Numero da conta: " + conta.getNumero());
                    System.out.println("Titular: " + conta.getTitular().getNome());
                    System.out.println("Saldo: R$" + conta.getSaldo());
                }

            } else if(opcao == 3) {
                System.out.println("Digite o numero da conta: ");
                String numero = scan.nextLine();
                System.out.println("Digite o valor a ser sacado: ");
                double valor = scan.nextDouble();
                scan.nextLine();

                Conta conta = null;
                for(Conta c : contas) {
                    if(c.getNumero().equals(numero)) conta = c;
                }

                if(conta == null) {
                    System.out.println("Conta nao encontrada!");
                } else {
                    if(conta.sacar(valor)) {
                        System.out.println("Saque efetuado com sucesso!");
                    } else {
                        System.out.println("Saque nao efetuado!");
                    }
                }

            } else if(opcao == 4) {
                System.out.println("Digite o numero da conta: ");
                String numero = scan.nextLine();
                System.out.println("Digite o valor a ser depositado: ");
                double valor = scan.nextDouble();
                scan.nextLine();

                Conta conta = null;
                for(Conta c : contas) {
                    if(c.getNumero().equals(numero)) conta = c;
                }

                if(conta == null) {
                    System.out.println("Conta nao encontrada!");
                } else {
                    conta.depositar(valor);
                    System.out.println("Deposito realizado com sucesso!");
                }

            } else if(opcao == 5) {
                System.out.println("Digite o numero da conta de origem: ");
                String numeroOrigem = scan.nextLine();
                System.out.println("Digite o valor a ser transferido: ");
                double valor = scan.nextDouble();
                scan.nextLine();
                System.out.println("Digite o numero da conta de destino: ");
                String numeroDestino = scan.nextLine();

                Conta origem = null;
                Conta destino = null;
                for(Conta c : contas) {
                    if(c.getNumero().equals(numeroOrigem)) origem = c;
                    if(c.getNumero().equals(numeroDestino)) destino = c;
                }

                if(origem == null || destino == null) {
                    System.out.println("Conta nao encontrada!");
                } else {
                    if(origem.transferir(valor, destino)) {
                        System.out.println("Transferencia efetuada com sucesso!");
                    } else {
                        System.out.println("Transferencia nao efetuada!");
                    }
                }
            }
        }
    }
}