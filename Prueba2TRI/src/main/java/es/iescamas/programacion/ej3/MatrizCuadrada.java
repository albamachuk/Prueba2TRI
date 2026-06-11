package es.iescamas.programacion.ej3;

import java.util.Arrays;

public class MatrizCuadrada extends MatrizDatos{
	public MatrizCuadrada(int[][] datos) {
		super(datos);
		
	}
	
	public void mostrarDatos() {
		int contador = 0;
		for (int i = 0; i < getDatos().length; i++) {
			contador += i;
		}
		System.out.println(Arrays.deepToString(sumar(getDatos())) + " " + contador + " x " + contador);
	}
	
	
}
