package es.iescamas.programacion.ej1;

public class Main {

	public static void main(String[] args) {
		Libro l1 = new Libro("La vida de Juanjo", "Alba", 2008, 44.56);
		Libro l2 = new Libro("Juanjo contraataca", "Pedro", 2010, 25.67);
		System.out.println(l1.mostrarFicha());
		System.out.println(l2.mostrarFicha());
		
		if (l1.getAnyo() > l2.getAnyo()) {
			System.out.println(l1.getTitulo() + " es más reciente que " + l2.getTitulo());
		} else if (l1.getAnyo() < l2.getAnyo()) {
			System.out.println(l2.getTitulo() + " es más reciente que " + l1.getTitulo());
		} else {
			System.out.println("Misma edición");
		}
		
		
		for (double i = 0.05; i <= 0.20;) {
			double desc = l1.getPrecio() * (1 - i);
			System.out.println("El precio de " + l1.getTitulo() + " con un descuento de " + i*100 + "%" + " es " + desc);
			i += 0.05;
		}
		
		
	}

}
