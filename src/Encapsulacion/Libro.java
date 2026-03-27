package Encapsulacion;

public class Libro {

	private String titulo;
	private String autor;
	private int paginas;
	
	
	public Libro(String titulo, String autor, int paginas) {
		this.titulo = titulo;
		this.autor = autor;
		this.paginas = paginas;
	}
	
	
	
	public boolean eslargo() {
		return paginas>300;
	}
	
	public void describir() {
		System.out.println("Libro: "+titulo);
		System.out.println("Autor: "+autor);
		System.out.println("Paginas: "+paginas+" Es largo: ");
		if(eslargo())System.out.println("Si.");
		else System.out.println("No.");
	}
}
