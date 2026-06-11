package es.iescamas.programacion.ej3;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		int [][] m1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
		int [][] otra = {{9, 8, 7}, {6, 5, 4}, {3, 2, 1}};
		
		MatrizDatos mat1 = new MatrizDatos(m1);
		
		MatrizCuadrada mac2 = new MatrizCuadrada(otra);
		
		OperableMatriz[] operables = {mat1, mac2};
		
		for (OperableMatriz operableMatriz : operables) {
			operableMatriz.mostrarResultado();;
		}
			
		
		
		
	}

}
