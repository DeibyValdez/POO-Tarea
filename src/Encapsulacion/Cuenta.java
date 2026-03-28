package Encapsulacion;

public class Cuenta {
	
	private String titular;
	private double saldo;
	
	public Cuenta(String titular, double saldo) {
		this.titular = titular;
		this.saldo = saldo;
	}
	
	public void depositar(double monto) {
		saldo = saldo + monto;
		System.out.println("Se deposito: Q" + monto);
	}
	
	public void retirar(double monto) {
		// no se permite saldo negativo
		if (monto > saldo) {
			System.out.println("No se puede retirar Q" + monto + ", saldo insuficiente");
		} else {
			saldo = saldo - monto;
			System.out.println("Se retiro: Q" + monto);
		}
	}
	
	public void mostrarSaldo() {
		System.out.println("Titular: " + titular);
		System.out.println("Saldo actual: Q" + saldo);
	}
}