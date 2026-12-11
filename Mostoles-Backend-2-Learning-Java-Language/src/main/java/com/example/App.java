void main() {
	
	
	/*
	 * Creacion o instalacion de nuestro primer objeto de tipo persona
	 * 
	 * ¿Como se crea o unstancia un objeto?
	 * 
	 * Utilizando un operador llamado new como prefijo de un constructor
	 * (metodo que tiene el mismo nombre de la clase)
	 * 
	 * La sentencia siguiente crea un objeto al cual no es posible acceder porque no se le ha asignado a ninguna variable la direccion, la referencia, de la zona de memoria donde ha sido creado el objeto, por una parte, y por otra, el objeto creado tendria una vida muy efimera porque el mecanismo de recoleccion de basura(garbage collector) de la JVM entraria y eliminaria el objeto del HEAP al no estar siendo referenciado por nadie. 
	 * */
	
	new Persona();
	
	/* ¿Como tener una referncia del objeto creado?
	 * pues declarando una variable del mismo objeto que se va a crear*/
	
	Persona Persona1 = new Persona();	
	
	/* Puedo acceder acceder ahora a las propiedades del objeto creado porque tengo una referencia, tengo su direccion, en la variablee persona1*/
	
	Persona1.nombre = "Belen";
	Persona1.primerApellido = "Peñas";
	
	IO.println("Nombre del objeto persona1: " + Persona1.nombre);
	
	Persona Persona2 = new Persona("Vivian", 1.65);
	Persona Persona3 = new Persona("Vivian", 1.65);
	
	if (Persona2 == Persona3)
		IO.println("Las referencias apuntan a la misma zona de memoria");
	else 
		IO.println("Las referencias apuntan a zonas diferentes en la memoria");
	/* Quiero imprimir en la consola las propiedades del objeto que se le ha asignado a la variable de referencia Persona3*/

	IO.println("Imprimiendo persona3");
	IO.println(Persona3.toString());
	
	/* Comparar Persona2 y persona3, es decir, el contenido para ver si son iguales*/
	if (Persona2.equals(Persona3))
		IO.println("El mismo contenido");
	else 
		IO.println("no tienen el mismo contenido");
	}
	
