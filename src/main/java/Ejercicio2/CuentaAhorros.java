package Ejercicio2;

public class CuentaAhorros extends CuentaBancaria{

    public CuentaAhorros(int saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void depositar(int monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito en Ahorros: " + monto + " Saldo nuevo: " + this.saldo);
        }
    }

    @Override
    public void retirar(int monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retiro de Ahorros: " + monto + ". Saldo nuevo: " + this.saldo);
        } else {
            System.out.println("No se puede retirar, fondos insuficientes");
        }
    }
}
