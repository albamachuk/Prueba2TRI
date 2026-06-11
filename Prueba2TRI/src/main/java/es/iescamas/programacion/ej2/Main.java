package es.iescamas.programacion.ej2;



public class Main {

	public static void main(String[] args) {
		Libro l1 = new Libro("Juanjo biografía", "Picapiedra", 2007, 36.35);
		LibroDigital ld2 = new LibroDigital("Juanjo contraataca", "Pedro", 2010, 25.67, "EPUB");
		
		Catalogable [] catalogo = {l1, ld2};
		
		for (Catalogable catalogable : catalogo) {
			catalogable.mostrarEnCatalogo();
		}

	}

}
