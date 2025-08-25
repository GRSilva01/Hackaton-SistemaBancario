package com.HackatonDev;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("==Seja bem vindo ao AgiBank!==\nDeseja criar uma conta:\n1- Sim\n2- Não");
        int criarConta = ler.nextInt();
        ler.nextLine();
        if (criarConta == 1){
            Cliente c1 = new Cliente("", "");
            System.out.println("Insira seu nome: ");
            String nome = ler.nextLine();
            c1.setNome(nome);
            System.out.println("Digite seu CPF: ");
            String cpf = ler.nextLine();
            c1.setCpf(cpf);
            Conta conta1 = new ContaCorrente(1001, c1);
            Conta conta2 = new ContaPoupanca(2002, c1);
            int opc;
            do {
                System.out.println("===Seja bem-vindo " + c1.getNome() + ".=== \nSelecione qual opção deseja: \n" +
                                   "1- Depositar na conta corrente. \n" +
                                   "2- Depositar conta poupança (Juros de 1% ao mes).\n" +
                                   "3- Exibir informaçoes da conta.\n" +
                                   "4- Sacar conta corrente/poupança.\n" +
                                   "0- Sair do sistema.");
                opc = ler.nextInt();
                switch (opc){
                    case 1:{
                        System.out.println("Digite o valor: ");
                        double valor = ler.nextDouble();
                        if (valor <= 0){
                            System.out.println("Valor invalido!");
                        }else {
                            conta1.depositar(valor);
                            System.out.printf("saldo atualizado! R$%.2f\n", conta1.getSaldo());
                        }
                        break;
                    }
                    case 2:{
                        System.out.println("Digite o valor: ");
                        double valor = ler.nextDouble();
                        System.out.println("Quantos meses ira guardar esse valor: ");
                        int meses = ler.nextInt();
                        if (valor <= 0 && meses < 0){
                            System.out.println("Valores invalido!");
                        }else {
                            conta2.depositar(valor);
                            for (int i = 0; i < meses; i++) {
                                conta2.aplicarJuros();
                            }
                            System.out.printf("saldo atualizado após %d meses! R$%.2f\n",meses, conta2.getSaldo());
                        }
                        break;
                    }
                    case 3:{
                        System.out.println("\n=====================================\n" +
                                           "Titular: " + conta1.getTitular().getNome());
                        System.out.println("CPF: " + c1.getCpf());
                        System.out.printf("Conta corrente: R$%.2f\n", conta1.getSaldo());
                        System.out.printf("Conta poupança: R$%.2f", conta2.getSaldo());
                        System.out.println("\n=====================================\n");
                        break;
                    }
                    case 4:{
                        System.out.println("\nDe qual conta deseja sacar: " +
                                "\n1- Conta corrente." +
                                "\n2- Conta poupança.");
                        int escolhaConta;
                        escolhaConta = ler.nextInt();
                        if (escolhaConta == 1){
                            System.out.println("Valor a ser sacado: ");
                            double valor = ler.nextDouble();
                            conta1.sacar(valor);
                        }else if(escolhaConta == 2){
                            System.out.println("Valor a ser sacado: ");
                            double valor = ler.nextDouble();
                            conta2.sacar(valor);
                        }else {
                            System.out.println("Opçao invalida.\nTente novamente!\n");
                        }
                        break;
                    }
                    case 0:{
                        System.out.println("Saindo do sistema...");
                        break;
                    }
                    default:{
                        break;
                    }

                }
            }while (opc != 0);
        }else if (criarConta == 2){
            System.out.println("Ok, até breve!\nSaindo do sistema...");
        }else{
            System.out.println("Número invalido!");
        }

    }
}
