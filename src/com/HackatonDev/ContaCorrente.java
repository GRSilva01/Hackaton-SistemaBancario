package com.HackatonDev;

class ContaCorrente extends Conta {
    public ContaCorrente(int numeroConta, Cliente titular) {
        super(numeroConta, titular);
    }

    @Override
    public void aplicarJuros() {
    }
}
