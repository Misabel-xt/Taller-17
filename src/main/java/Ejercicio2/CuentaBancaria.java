package Ejercicio2;

/*1. Define una clase base CuentaBancaria y una clase derivada CuentaAhorros.
2. Asegúrate de que CuentaAhorros cumpla el LSP sin introducir restricciones inesperadas.
*/

public abstract class CuentaBancaria {
    protected double saldo;

    public CuentaBancaria(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public abstract void depositar(int monto);
    public abstract void retirar(int monto);

}
