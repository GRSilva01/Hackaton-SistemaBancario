package com.HackatonDev;

abstract class Conta implements IOperacoesBancarias {
    private int numeroConta;
    private double saldo;
    private Cliente titular;

    public Conta(int numeroConta, Cliente titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.printf("saldo atualizado! R$%.2f\n", saldo);
        }else{
            System.out.println("Saldo insuficiente ou valor invalido!\nTente novamente.");
        }
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public abstract void aplicarJuros();
}