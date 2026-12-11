import com.example2.Coche;
import com.example2.Modelo;

void main() {

	/*
	 * Creacion o instalacion de nuestro primer objeto de tipo persona
	 * 
	 * ¿Como se crea o unstancia un objeto?
	 * 
	 * Utilizando un operador llamado new como prefijo de un constructor (metodo que
	 * tiene el mismo nombre de la clase)
	 * 
	 * La sentencia siguiente crea un objeto al cual no es posible acceder porque no
	 * se le ha asignado a ninguna variable la direccion, la referencia, de la zona
	 * de memoria donde ha sido creado el objeto, por una parte, y por otra, el
	 * objeto creado tendria una vida muy efimera porque el mecanismo de recoleccion
	 * de basura(garbage collector) de la JVM entraria y eliminaria el objeto del
	 * HEAP al no estar siendo referenciado por nadie.
	 */

	new Persona();

	/*
	 * ¿Como tener una referncia del objeto creado? pues declarando una variable del
	 * mismo objeto que se va a crear
	 */

	Persona Persona1 = new Persona();

	/*
	 * Puedo acceder acceder ahora a las propiedades del objeto creado porque tengo
	 * una referencia, tengo su direccion, en la variablee persona1
	 */

	Persona1.nombre = "Belen";
	Persona1.primerApellido = "Peñas";

	IO.println("Nombre del objeto persona1: " + Persona1.nombre);

	Persona Persona2 = new Persona("Vivian", 1.65);
	Persona Persona3 = new Persona("Vivian", 1.65);

	if (Persona2 == Persona3)
		IO.println("Las referencias apuntan a la misma zona de memoria");
	else
		IO.println("Las referencias apuntan a zonas diferentes en la memoria");
	/*
	 * Quiero imprimir en la consola las propiedades del objeto que se le ha
	 * asignado a la variable de referencia Persona3
	 */

	IO.println("Imprimiendo persona3");
	IO.println(Persona3.toString());

	/*
	 * Comparar Persona2 y persona3, es decir, el contenido para ver si son iguales
	 */
	if (Persona2.equals(Persona3))
		IO.println("El mismo contenido");
	else
		IO.println("no tienen el mismo contenido");

	/*
	 * LOS MODIFICADORES DE ACCESO
	 * 
	 * 1- PUBLIC 2- PRIVATE 3- PROTECTED 4- PACKAGE PRIVATE(PRIVADO DEL PAQUETE)(POR
	 * DEFECTO)
	 */

	Coche coche1 = new Coche();

	/*
	 * Asignamos un nombre al propietario del coche( hay que ponerlo en publico en
	 * Coche, si no no es posible)
	 * 
	 * coche1.Propietario;
	 */

	/*
	 * El modificador de acceso privado(Private) implica que el elemento (Variable
	 * miembro o metodo de la clase) solamente puede ser accesible dentro de la
	 * propia clase, fuera de la clase ni tan siguiera por una instancia de la misma
	 * clase
	 */

	/*
	 * IMPORTANTE!!!
	 * 
	 * Una clase bien diseñada es aquella que tiene todas sus propiedades con
	 * modificador de acceso private y que solamente se relaciona con el mundo
	 * exterior a traves de metodos publicos denominados getter and setter, que
	 * acceden a dichas propiedades privadas
	 */

	coche1.setMarca("Renault");

	/*
	 * Para establecer el propietario del coche:
	 */

	// 1- Creando un objeto Persona previamente y pasandolo como parametro al metodo
	// publico setpropietario
	Persona propietarioCoche1 = new Persona();

	// intentamos agregar un nombre al propietario del coche1

	propietarioCoche1.nombre = "Eliso";

	coche1.setPropietario(propietarioCoche1);

	// Definir el modelo del coche 1

	coche1.setModelo(Modelo.SCENIC);

	IO.println("Datos del coche 1");
	IO.println(coche1);

	// hemos podido porque estamos en el mismo paquete

	/*
	 * 2- Pasandolo directamente el objeto persona al metodo setpropietario, SIN
	 * instanciar o crear el objeto previamente
	 */

	Coche coche2 = new Coche();

	coche2.setPropietario(new Persona("Julian", 1.70));
	
	/* Cuando se va a declarar una variable, si el compilador puede inferir el tipo de dato de dicha variable, es preferible especificar explicitamente el tipo de dato, y aqui presentamos la palabra reservada var, que no es de Java 8 si no de versiones posteriores*/
	
	var coche3 = new Coche();

}