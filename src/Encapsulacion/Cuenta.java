package Encapsulacion;

public class Cuenta {
    private String titular;
    private double saldo;

    
    public Cuenta(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Método para depositar
    public void depositar(double monto) {
            saldo += monto;
            System.out.println("Depósito de: " + monto);
    }

    // Método para retirar
    public void retirar(double monto) {
        if (monto > 0 && saldo >= monto) {//solo se ejecuta si el saldo no es negativo y si el saldo es mayor al retiro
            saldo -= monto;
            System.out.println("Retiro de: " + monto);
        } else {
            System.out.println("No se puede retirar (saldo insuficiente o monto inválido)");
        }
    }
    public void mostrar() {
    	System.out.println("Titular: "+titular);
    	System.out.println("Saldo final : Q"+saldo);
    }
	
}
