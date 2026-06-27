package taquilla.upc.pe;

/**
 * Modelo de boleto usado por la Taquilla para deserializar el JSON que entrega
 * BoletoServer. Esta clase ya esta completa.
 */
public class Boleto {
	public String codigo;
	public String cliente;
	public String pelicula;
	public String sala;
	public String butaca;
	public String funcion;
	public String formato;
	public String precio;
	public String fechahora;
	public String subject;
	public String htmlString;
}
