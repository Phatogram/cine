# ConsultaCartelera.py  (COMPLETO)
# Consulta una API publica externa de peliculas (TMDB) para obtener la
# cartelera actual (peliculas en exhibicion). Es un sistema externo (rutas.txt).
# Nota: TMDB requiere un API key gratuito; reemplace API_KEY por el suyo.
import requests

API_KEY = "REEMPLAZAR_CON_TU_API_KEY"

def en_cartelera():
    url = "https://api.themoviedb.org/3/movie/now_playing"
    params = {"api_key": API_KEY, "language": "es-PE", "page": 1}
    r = requests.get(url, params=params, timeout=10)
    r.raise_for_status()
    data = r.json()
    return [m.get("title") for m in data.get("results", [])]

if __name__ == "__main__":
    try:
        peliculas = en_cartelera()
        print("En cartelera:", peliculas[:10])
    except Exception as e:
        print("No se pudo consultar la cartelera:", e)
