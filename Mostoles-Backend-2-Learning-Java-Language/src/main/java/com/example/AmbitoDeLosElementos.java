package com.example;

/* Estudio del modificador Static
 * 
 * Los elementos (Variables y metodos) solamente pueden existir en el plano de las clases y en el plano de las instancias.
 * 
 * un elemento que existe en el plano de las clases es porque no necesita de una instancia (objeto) para poder existir, y tiene el modificar Static.
 * 
 * por otra parte, un elemento que se dice que vivie, existe, en el plano de las instancias es porque necesita de una instancia para poder existir.
*/

public class AmbitoDeLosElementos {
	
	static int contador = 3;
	int contador2 = 24;
	
	public static void main(String[] args) {
		
		System.out.println(contador);
		
		// var obj = new AmbitoDeLosElementos();
		
		System.out.println(new AmbitoDeLosElementos().contador2);
		
		var empleado1 = new Empleado();
		
	// a los elementos static se accede prefijandolos con el nombre de la clase
		
		System.out.println("la nacionalidad del empleado1 es " + Empleado.NACIONALIDAD);
		
	// viendo lo anterior nos damos cuenta de que el tipo enum es eminentemente static
		
	}
}
