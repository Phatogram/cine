package taquilla.upc.pe;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import com.google.gson.Gson;

import static spark.Spark.*;

/**
 * Taquilla  (PROYECTO BASE - INCOMPLETO)
 * --------------------------------------
 * Taquilla del cine que consume BoletoServer y muestra los boletos para
 * verificar que se hayan formado correctamente. Usa SparkJava (puerto 8080).
 *
 * Debe exponer:
 *   GET /panel      -> consume /boletos de BoletoServer y muestra un resumen  <-- TODO P1
 *   GET /panelhtml  -> consume /ticket de BoletoServer y lo muestra en HTML    <-- TODO P1
 *
 * El metodo consumeWebService(...) ya esta implementado y se puede reutilizar.
 */
public class Taquilla {

	// BoletoServer corre por defecto en el puerto 4567
	private static final String BASE = "http://127.0.0.1:4567";

	public static void main(String[] args) {
		System.out.println("Taquilla:");
		System.out.println(getCurrentTimeStamp());
		port(8080);

		get("/panel", (req, res) -> {
			res.type("text/html");
			String url = BASE + "/boletos";
			String cadena = consumeWebService(url);
			// TODO (Pregunta 1): convertir 'cadena' (JSON) a un objeto Boleto con Gson
			//   y devolver un resumen HTML con: codigo, cliente, pelicula, sala y butaca.
			//   Pista: Gson gson = new Gson();
			//          Boleto b = gson.fromJson(cadena, Boleto.class);
			return "TODO: mostrar el resumen del boleto consumido desde " + url;
		});

		get("/panelhtml", (req, res) -> {
			res.type("text/html");
			String url = BASE + "/ticket";
			// TODO (Pregunta 1): consumir 'url' y devolver el HTML recibido.
			return "TODO: mostrar el ticket HTML consumido desde " + url;
		});
	}

	/** Consume un servicio web por GET y devuelve la respuesta como texto. (COMPLETO) */
	private static String consumeWebService(String url) {
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpGet request = new HttpGet(url);
			CloseableHttpResponse response = httpClient.execute(request);
			String result = EntityUtils.toString(response.getEntity());
			response.close();
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			return "Error al consumir el servicio web:  " + url;
		}
	}

	public static java.sql.Timestamp getCurrentTimeStamp() {
		java.util.Date today = new java.util.Date();
		return new java.sql.Timestamp(today.getTime());
	}
}
