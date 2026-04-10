package Modelo;

public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        if (saldoInicial >=0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
            System.out.println("Saldo incicial invalido. Se establecio en 0.");
        }
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Deposito exitoso de: $" + monto);
        } else {
            System.out.println("Error: El monto a depositar debe ser positivo.");
        }
    }
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: El monto a dretirar debe ser positivo.");
        } else if (monto <= this.saldo) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso de: $" + monto);
        } else {
            System.out.println("Error: Fondos insuficientes. Saldo disponible: $" + this.saldo);
        }
    }

    public void mostrarSaldo() {
        System.out.println("Titular: " + titular + " | Saldo actual: $" + saldo);
    }
    public void transferir(CuentaBancaria destino, double monto) {
        if (monto <= 0) {
            System.out.println("Error: El monto a transferir debe ser positivo.");
        } else if (monto <= this.saldo) {
            this.saldo -= monto;
            destino.depositar(monto);
            System.out.println("Transferencia exitosa de $" + monto + " a " + destino.titular);
        } else {
            System.out.println("Error: Saldo insuficiente para transferir $" + monto);
        }
    }
}
