package app.upc.pe;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

/**
 * Sender  (PROYECTO BASE - INCOMPLETO)
 * ------------------------------------
 * Publica un mensaje de un boleto a una cola de ActiveMQ
 * (tcp://localhost:61616). El alumno debe completar el envio del mensaje.
 */
public class EnviarMQ {

	public static void main(String[] args) {
		enviarAMQ("BOL-0001|Ana Torres|Duna: Parte Dos|Sala 5|F12");
	}

	public static void enviarAMQ(String mensaje) {
		try {
			ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
			Connection connection = factory.createConnection();
			connection.start();

			Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
			Destination destino = session.createQueue("Boletos");
			MessageProducer productor = session.createProducer(destino);

			// TODO (Pregunta 1): crear un TextMessage con 'mensaje' y enviarlo con el productor.
			//   Pista: TextMessage tm = session.createTextMessage(mensaje);
			//          productor.send(tm);

			session.close();
			connection.close();
			System.out.println("Mensaje procesado.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
