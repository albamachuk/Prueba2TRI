package es.iescamas.programacion.ej3;

import java.util.Arrays;

public class MatrizDatos implements OperableMatriz{
	private int[][] datos;
	

	public MatrizDatos(int[][] datos) {
		this.datos = datos;
	}

	public int[][] getDatos() {
		return datos;
	}

	public void setDatos(int[][] datos) {
		this.datos = datos;
	}

	@Override
	public int[][] sumar(int[][] otra) {
		if (otra == null || datos.length != otra.length) {
			throw new IllegalArgumentException("La matriz introducida no puede ser nula");
		}
		int [][] nuevaMat = new int [datos.length][datos.length];
		for (int i = 0; i < datos.length; i++) {
			for (int j = 0; j < datos[0].length; j++) {
				nuevaMat[i][j] = datos[i][j] + otra[i][j];
			}
		}
		return nuevaMat;
	}

	@Override
	public void mostrarResultado() {
		System.out.println(Arrays.deepToString(sumar(datos)));
	}

	
	
	
	
}
