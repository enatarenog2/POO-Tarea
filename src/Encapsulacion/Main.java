package Encapsulacion;

public class Main {

	public static void main(String[] args) {
		
		//ejercicio1();
		//ejercicio2();
		//ejercicio3();
		//ejercicio4();
		//ejercicio5();
		//ejercicio6();
		ejercicio7();

	}

	//ejercicio 1
	public static void ejercicio1() {
		Persona per1 = new Persona("Juan","Rodriguez",35);
		Persona per2 = new Persona("Ana","Ramirez",30);
		Persona per3 = new Persona("Luis","Garcia",25);
		
		per1.mostrar();
		per2.mostrar();
		per3.mostrar();
	}
	
	//ejercicio 2
	public static void ejercicio2() {
		Rectangulo r1=new Rectangulo(5,10);
		Rectangulo r2=new Rectangulo(8,12);
		
		double area1=r1.area();
		double area2=r2.area();
		
		if(area1>area2) {
			System.out.println("El primer rectangulo tiene una area de: "+area1+ " mayor que el segundo rectangulo");
		}else {
			System.out.println("El segundo rectangulo tiene una area de: "+area2+ " mayor que el primer rectangulo");
		}
	}
	//ejercicio 3
	public static void ejercicio3() {
		Producto p1=new Producto(0001,"Azucar 2lb",12);
		Producto p2=new Producto(0002,"Leche 1lt",18);
		
		System.out.println("Precios antes del descuento: ");
		System.out.println(p1);
		System.out.println(p2);
		
		p1.aplicarDescuento(35);
		p2.aplicarDescuento(50);
		
		System.out.println("Precios despues del descuento: ");
		System.out.println(p1);
		System.out.println(p2);
	}
	//ejercicio 4
	public static void ejercicio4() {
		
		Cuenta c1=new Cuenta("Jose Lopez", 1500);
		c1.depositar(900);
		c1.retirar(1900);
		c1.mostrar();
	}
	
	//ejercicio 5
	public static void ejercicio5() {
		Libro lib1= new Libro ("Don Quijote de la mancha","Miguel de Cervantes Saavedra",1235);
		Libro lib2= new Libro ("El caballero de la armadura oxidada","Robert Fisher",112);
		Libro lib3= new Libro ("El Rinoceronte","Scott Alexander",129);
		
		lib1.describir();
		lib2.describir();
		lib3.describir();
	}
	//ejercicio 6
	public static void ejercicio6() {
		Calculadora.sumar(18, 60);
		Calculadora.restar(25, 30);
		Calculadora.multiplicar(56, 60);
		Calculadora.dividir(30, 5);
		Calculadora.dividir(0, 5);
		Calculadora.dividir(30, 0);


	}
	
	public static void ejercicio7() {
		Fecha f1 = new Fecha(15, 3, 2024);
		Fecha f2 = new Fecha(32, 5, 2023); 
		Fecha f3 = new Fecha(10, 13, 2022); 

		// Arreglo
		Fecha[] fechas = {f1, f2, f3};

		// Mostrar resultados
		for (Fecha f : fechas) {
		    System.out.println("\nFecha: " + f.getDia() + "/" + f.getMes() + "/" + f.getAnio());

		    if (f.esValida()) {
		        System.out.println("Fecha válida");
		    } else {
		        System.out.println("Fecha inválida");
		    }
		}
	}
}
