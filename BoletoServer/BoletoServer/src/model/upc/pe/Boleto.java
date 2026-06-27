package model.upc.pe;

/**
 * Modelo de un boleto (entrada) de una funcion de cine.
 *
 * NOTA (alumno): procesaDatos() arma el HTML del ticket reemplazando los
 * campos de la plantilla PlantillaBoleto.html.
 */
public class Boleto {
	public String codigo;     // codigo del boleto, ej. BOL-0001
	public String cliente;
	public String pelicula;
	public String sala;
	public String butaca;     // asiento, ej. F12
	public String funcion;    // horario, ej. 20:30
	public String formato;    // 2D / 3D / IMAX
	public String precio;
	public String fechahora;
	public String subject;
	public String htmlString;

	public void procesaDatos() {
		Lector lector = new Lector();
		String cadena = lector.plantilla("PlantillaBoleto.html");

		cadena = cadena.replace("$cliente", this.cliente);
		cadena = cadena.replace("$pelicula", this.pelicula);
		cadena = cadena.replace("$sala", this.sala);
		cadena = cadena.replace("$butaca", this.butaca);
		// TODO (Pregunta 1): faltan reemplazar dos campos de la plantilla
		//                    ($funcion y $precio). Complete las dos lineas.

		this.htmlString = cadena;
	}
}
