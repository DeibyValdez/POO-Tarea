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
	
	// retorna true si tiene mas de 300 paginas
	public boolean esLargo() {
		if (paginas > 300) {
			return true;
		} else {
			return false;
		}
	}
	
	public void mostrar() {
		System.out.println("Titulo: " + titulo);
		System.out.println("Autor: " + autor);
		System.out.println("Paginas: " + paginas);
		System.out.println("Es largo: " + esLargo());
	}
}