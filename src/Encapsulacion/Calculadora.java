package Encapsulacion;

public class Calculadora {

	public static double sumar(double a,double b) {
		
		System.out.println("La suma de "+a+" + "+b+" es: ");	
		System.out.println(a+b);
		return 0;
	
	}
	public static double restar(double a,double b) {
		
		System.out.println("La resta de "+a+" -  "+b+" es: ");	
		System.out.println(a-b);
		return 0;
	
	}
	public static double multiplicar(double a,double b) {
		
		System.out.println("La multiplicacion de "+a+" *  "+b+" es: ");	
		System.out.println(a*b);
		return 0;
	
	}
	public static double dividir(double a,double b) {
		System.out.println("La diivision de  "+a+" /  "+b+" es: ");	
		if(b==0) {
		System.out.println("no se puede dividir entre 0");	
		return 0 ;
		}
		System.out.println(a/b);
		return 0;
	
	}
}
