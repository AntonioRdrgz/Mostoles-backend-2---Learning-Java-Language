package com.example;

public class Empleado {
	
	private String nombre;
	private Dpto dpto;
	
	public static final String NACIONALIDAD = "España";

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Dpto getDpto() {
		return dpto;
	}

	public void setDpto(Dpto dpto) {
		this.dpto = dpto;
	}
	
	

}
