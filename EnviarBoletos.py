# EnviarBoletos.py  (BASE - INCOMPLETO)
# Envia boletos a una cola de ActiveMQ por STOMP.
# El alumno debe COMPLETAR la generacion de los datos con Faker (TODO Pregunta 3).
from faker import Faker
import stomp

fake = Faker('es_ES')
sep = "|"
conn = stomp.Connection([('localhost', 61613)])
conn.connect('guest', 'guest', wait=True)

peliculas = ["Duna: Parte Dos", "Intensa-Mente 2", "Deadpool y Lobezno",
             "Godzilla y Kong", "Wicked", "Moana 2"]

for x in range(10):
    cliente = fake.name()
    # TODO (Pregunta 3): generar con Faker datos DISTINTOS para cada boleto:
    #   codigo  = "BOL-" + str(fake.unique.random_int(min=1, max=9999))
    #   pelicula= ... (elegir una de 'peliculas')
    #   butaca  = ... (fila + numero, ej. random.choice('ABCDEFG') + str(random.randint(1,20)))
    #   y armar la cadena:  codigo|cliente|pelicula|butaca
    cadena = "TODO_codigo" + sep + cliente + sep + "TODO_pelicula" + sep + "TODO_butaca"
    conn.send('/queue/Boletos', cadena)
    print(x, cadena)

conn.disconnect()
