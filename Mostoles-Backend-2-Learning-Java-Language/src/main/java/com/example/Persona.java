/* La clase persona es una plantilla a partir de la cual podremos crear 			o instanciar objetos Persona, que tambien se le llama objetos de tipo persona, porque la clase es tanto una plantilla como un tipo de dato
 */
package com.example;

import java.util.Objects;

public class Persona extends Object {
	
	/* Propiedades, variables miembros de la clase, campos de la clase y atributos de la clase, es todo LO MISMO. Es lo que caracteriza al futuro objeto que vamos a crear a partir de esta plantilla */
	/*
	 * Al modificador de acceso de los siguientes campos, variables miembros de la clase, propiedades o atributos es 
	 * Privado del paquete, que quiere decir, que en el mismo paquete son accesibles, se pueden leer y modificar,
	 * pero no en otro paquete.
	 * A los efectos del mismo paquete es como si fueran publicas, las propiedades.
	 * */

	String nombre;
	String primerApellido;
	String segundoApellido;
	double estatura;
	
	
	/* Los constructores: Son metodos que tienen el mismo nombre que la clase, y que se diferencian por los parametro que recibe.
	 * 
	 * IMPORTANTE: Cuando se crea una clase, automaticamente, se le asigna un constructor sin parametros, que se perderia si creas otro constructor
	 * 
	 * ¿Como es posible que el constructor sin parametro se capaz de crear o instanciar un objeto cuando en el cuerpo del metodo, del constructor, no hay ninguna sentencia?
	 * 
	 * Respuesta: Todas las clases heredan de la clase object que si sabe como crear un objeto*/
	
	/*
	 * public Persona() { super(); // TODO Auto-generated constructor stub }
	 */
	
	
	public Persona(String nombre, double estatura) {
		
		/* Antes de Java 25 no era posible tener ninguna sentencia antes de la llamada al metodo super()*/ 
		
		if (nombre.isEmpty()) {
			IO.println("El nombre no puede estar vacio");
		}
		super();
		this.nombre = nombre;
		this.estatura = estatura;
	}


	public Persona() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", estatura=" + estatura + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(Double.valueOf(estatura), nombre);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Double.doubleToLongBits(estatura) == Double.doubleToLongBits(other.estatura)
				&& Objects.equals(nombre, other.nombre);
	}
	
	
}
