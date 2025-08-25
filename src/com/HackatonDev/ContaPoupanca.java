package com.HackatonDev;

class ContaPoupanca extends Conta {
    public ContaPoupanca(int numeroConta, Cliente titular) {
        super(numeroConta, titular);
    }

    @Override
    public void aplicarJuros() {
        double novoSaldo = getSaldo() * 1.01;
        setSaldo(novoSaldo);
    }
}