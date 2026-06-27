package server.upc.pe;

import static spark.Spark.*;

import java.text.SimpleDateFormat;

import com.google.gson.Gson;

import model.upc.pe.*;

/**
 * BoletoServer  (PROYECTO BASE - INCOMPLETO)
 * ------------------------------------------
 * Servicio del cine que publica los boletos (entradas) a partir de la
 * plantilla PlantillaBoleto.html. Usa SparkJava (puerto por defecto 4567).
 *
 * Debe exponer:
 *   GET /hola     -> prueba de vida (ya implementado)
 *   GET /boletos  -> el/los boleto(s) en formato JSON   <-- TODO Pregunta 1
 *   GET /ticket   -> el/los boleto(s) en formato HTML    <-- TODO Pregunta 1
 *
 * El alumno debe COMPLETAR las partes marcadas con // TODO.
 */
public class BoletoServer {

	public static void main(String[] args) {
		System.out.println("BoletoServer:");
		System.out.println(getCurrentTimeStamp());

		get("/hola", (req, res) -> "Cine - servicio de boletos activo");

		get("/boletos", (req, res) -> {
			res.type("application/json");
			Boleto boleto = generaData();
			// TODO (Pregunta 1): serializar 'boleto' a JSON con Gson y devolverlo.
			//   Pista: Gson gson = new Gson(); return gson.toJson(boleto);
			return "TODO: devolver el boleto como JSON";
		});

		get("/ticket", (req, res) -> {
			res.type("text/html");
			Boleto boleto = generaData();
			// TODO (Pregunta 1): devolver el HTML del ticket (boleto.htmlString).
			return "TODO: devolver el ticket en HTML";
		});
	}

	/**
	 * Genera los datos de un boleto.
	 * INCOMPLETO: faltan campos y la llamada que arma el HTML.
	 */
	private static Boleto generaData() {
		Boleto boleto = new Boleto();
		boleto.codigo = "BOL-0001";
		boleto.cliente = "Ana Torres";
		boleto.pelicula = "Duna: Parte Dos";
		boleto.sala = "Sala 5";
		boleto.butaca = "F12";
		// TODO (Pregunta 1): asignar los campos faltantes:
		//   funcion (ej. "20:30"), formato (ej. "3D"), precio (ej. "S/ 25.00"),
		//   subject (ej. "Tu boleto de cine") y fechahora con el
		//   formato dd/MM/yyyy HH:mm:ss.
		// TODO (Pregunta 1): invocar boleto.procesaDatos() para construir el HTML.
		return boleto;
	}

	public static java.sql.Timestamp getCurrentTimeStamp() {
		java.util.Date today = new java.util.Date();
		return new java.sql.Timestamp(today.getTime());
	}

	// Utilidad disponible para formatear la fecha si la necesita:
	@SuppressWarnings("unused")
	private static String ahora() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		return sdf.format(getCurrentTimeStamp());
	}
}
