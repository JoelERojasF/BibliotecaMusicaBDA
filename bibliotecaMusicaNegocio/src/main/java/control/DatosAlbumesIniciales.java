/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import Entidades.AlbumEntidad;
import Entidades.ArtistaEntidad;
import Enums.GeneroMusicalEnum;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author urias
 */
public class DatosAlbumesIniciales {

    private DatosAlbumesIniciales() {
    }

    public static List<AlbumEntidad> crear(List<ArtistaEntidad> artistas) {
        if (artistas == null || artistas.isEmpty()) {
            throw new IllegalArgumentException("Primero debes cargar la lista de artistas.");
        }

        Map<String, ArtistaEntidad> artistaPorNombre = new HashMap<>();

        for (ArtistaEntidad artista : artistas) {
            if (artista != null && artista.getNombre() != null) {
                artistaPorNombre.put(artista.getNombre(), artista);
            }
        }

        String[][] datos = {
            {"Valeria Solís", "Días de Sol", "/imagenes/albumes/dias_de_sol.jpg", "2022-04-12", "INDIE"},
            {"Valeria Solís", "Noches de Abril", "/imagenes/albumes/noches_de_abril.jpg", "2024-02-20", "INDIE"},
            {"Mateo Rivas", "Primer Vuelo", "/imagenes/albumes/primer_vuelo.jpg", "2021-03-15", "POP"},
            {"Mateo Rivas", "Entre Mundos", "/imagenes/albumes/entre_mundos.jpg", "2023-07-20", "POP"},
            {"Camila Torres", "Colores del Alma", "/imagenes/albumes/colores_del_alma.jpg", "2020-05-10", "POP"},
            {"Camila Torres", "Ecos del Corazón", "/imagenes/albumes/ecos_del_corazon.jpg", "2023-09-18", "POP"},
            {"Daniel Cruz", "Kilómetros", "/imagenes/albumes/kilometros.jpg", "2021-02-14", "ROCK"},
            {"Daniel Cruz", "Sin Dirección", "/imagenes/albumes/sin_direccion.jpg", "2024-06-12", "ROCK"},
            {"Sofía Navarro", "Pequeños Instantes", "/imagenes/albumes/pequenos_instantes.jpg", "2022-01-20", "INDIE"},
            {"Sofía Navarro", "Tiempo Perdido", "/imagenes/albumes/tiempo_perdido.jpg", "2024-04-10", "INDIE"},
            {"Adrián Vega", "Circuitos", "/imagenes/albumes/circuitos.jpg", "2021-08-15", "ELECTRONICA"},
            {"Adrián Vega", "Frecuencia", "/imagenes/albumes/frecuencia.jpg", "2023-11-12", "ELECTRONICA"},
            {"Lucía Montes", "Melodías de Medianoche", "/imagenes/albumes/melodias_medianoche.jpg", "2020-10-10", "JAZZ"},
            {"Lucía Montes", "Jazz en la Lluvia", "/imagenes/albumes/jazz_lluvia.jpg", "2023-05-20", "JAZZ"},
            {"Emilio Santos", "Voces del Silencio", "/imagenes/albumes/voces_silencio.jpg", "2021-04-15", "ROCK"},
            {"Emilio Santos", "Punto de Partida", "/imagenes/albumes/punto_partida.jpg", "2024-08-10", "ROCK"},
            {"Mariana León", "Mariposas", "/imagenes/albumes/mariposas.jpg", "2020-06-12", "POP"},
            {"Mariana León", "Después del Invierno", "/imagenes/albumes/despues_invierno.jpg", "2023-10-15", "POP"},
            {"Nicolás Fuentes", "Mapas", "/imagenes/albumes/mapas.jpg", "2021-07-10", "INDIE"},
            {"Nicolás Fuentes", "Lugares Lejanos", "/imagenes/albumes/lugares_lejanos.jpg", "2024-01-20", "INDIE"},
            {"Isabella Reyes", "Espejos", "/imagenes/albumes/espejos.jpg", "2020-09-12", "RB"},
            {"Isabella Reyes", "Luz Interior", "/imagenes/albumes/luz_interior.jpg", "2023-12-10", "RB"},
            {"Gabriel Molina", "Blue Nights", "/imagenes/albumes/blue_nights.jpg", "2021-05-15", "JAZZ"},
            {"Gabriel Molina", "Café y Jazz", "/imagenes/albumes/cafe_jazz.jpg", "2024-02-12", "JAZZ"},
            {"Renata Castillo", "Sin Miedo", "/imagenes/albumes/sin_miedo.jpg", "2020-04-20", "POP"},
            {"Renata Castillo", "Nuevos Comienzos", "/imagenes/albumes/nuevos_comienzos.jpg", "2023-08-15", "POP"},
            {"Sebastián Luna", "Cenizas", "/imagenes/albumes/cenizas.jpg", "2021-01-15", "ROCK"},
            {"Sebastián Luna", "Tormenta", "/imagenes/albumes/tormenta.jpg", "2024-05-20", "ROCK"},
            {"Elena Vargas", "Flores de Invierno", "/imagenes/albumes/flores_invierno.jpg", "2020-11-10", "INDIE"},
            {"Elena Vargas", "El Otro Lado", "/imagenes/albumes/el_otro_lado.jpg", "2023-06-15", "INDIE"},
            {"Los Ecos del Norte", "Luces de Medianoche", "/imagenes/albumes/luces_medianoche.jpg", "2020-11-01", "ROCK_ALTERNATIVO"},
            {"Los Ecos del Norte", "Fuego y Niebla", "/imagenes/albumes/fuego_niebla.jpg", "2023-06-14", "ROCK_ALTERNATIVO"},
            {"Horizonte Azul", "Cielos Lejanos", "/imagenes/albumes/cielos_lejanos.jpg", "2021-02-10", "INDIE"},
            {"Horizonte Azul", "Horizonte Infinito", "/imagenes/albumes/horizonte_infinito.jpg", "2024-03-15", "INDIE"},
            {"Vértigo", "Caída Libre", "/imagenes/albumes/caida_libre.jpg", "2020-07-20", "ROCK"},
            {"Vértigo", "Gravedad", "/imagenes/albumes/gravedad.jpg", "2023-10-10", "ROCK"},
            {"Luna Eléctrica", "Electricidad", "/imagenes/albumes/electricidad.jpg", "2021-04-15", "ELECTRONICA"},
            {"Luna Eléctrica", "Desconexión", "/imagenes/albumes/desconexion.jpg", "2024-07-20", "ELECTRONICA"},
            {"Los Viajeros", "Rutas Perdidas", "/imagenes/albumes/rutas_perdidas.jpg", "2020-03-12", "POP"},
            {"Los Viajeros", "Kilómetro Final", "/imagenes/albumes/kilometro_final.jpg", "2023-09-20", "POP"},
            {"Ritmo Salvaje", "Instinto", "/imagenes/albumes/instinto.jpg", "2021-01-10", "ROCK"},
            {"Ritmo Salvaje", "Furia", "/imagenes/albumes/furia.jpg", "2024-04-15", "ROCK"},
            {"Niebla Roja", "Sombras", "/imagenes/albumes/sombras.jpg", "2020-06-20", "ROCK_ALTERNATIVO"},
            {"Niebla Roja", "Rojo Carmesí", "/imagenes/albumes/rojo_carmesi.jpg", "2023-12-15", "ROCK_ALTERNATIVO"},
            {"Mar Abierto", "Mareas", "/imagenes/albumes/mareas.jpg", "2021-06-10", "INDIE"},
            {"Mar Abierto", "Océanos", "/imagenes/albumes/oceanos.jpg", "2024-02-20", "INDIE"},
            {"Neón", "Luz Artificial", "/imagenes/albumes/luz_artificial.jpg", "2020-08-15", "ELECTRONICA"},
            {"Neón", "Pulsaciones", "/imagenes/albumes/pulsaciones.jpg", "2023-11-10", "ELECTRONICA"},
            {"Los Errantes", "Tierra Extraña", "/imagenes/albumes/tierra_extrana.jpg", "2021-05-20", "ROCK"},
            {"Los Errantes", "Caminos", "/imagenes/albumes/caminos.jpg", "2024-06-10", "ROCK"},
            {"Prisma", "Fragmentos", "/imagenes/albumes/fragmentos.jpg", "2020-04-12", "POP"},
            {"Prisma", "Transparencia", "/imagenes/albumes/transparencia.jpg", "2023-08-20", "POP"},
            {"Frecuencia Cero", "Ruido Blanco", "/imagenes/albumes/ruido_blanco.jpg", "2021-09-10", "ROCK_ALTERNATIVO"},
            {"Frecuencia Cero", "Señales", "/imagenes/albumes/senales.jpg", "2024-01-15", "ROCK_ALTERNATIVO"},
            {"Jardín Lunar", "Jardines Secretos", "/imagenes/albumes/jardines_secretos.jpg", "2020-10-15", "INDIE"},
            {"Jardín Lunar", "Luz de Luna", "/imagenes/albumes/luz_de_luna.jpg", "2023-05-10", "INDIE"},
            {"Código Sonoro", "Ondas", "/imagenes/albumes/ondas.jpg", "2021-07-15", "ELECTRONICA"},
            {"Código Sonoro", "Resonancia", "/imagenes/albumes/resonancia.jpg", "2024-03-10", "ELECTRONICA"},
            {"Los Últimos Días", "El Último Verano", "/imagenes/albumes/ultimo_verano.jpg", "2020-12-10", "ROCK"},
            {"Los Últimos Días", "Días Grises", "/imagenes/albumes/dias_grises.jpg", "2023-10-20", "ROCK"}
        };

        List<AlbumEntidad> albumes = new ArrayList<>();

        for (String[] dato : datos) {
            String nombreArtista = dato[0];
            ArtistaEntidad artista = artistaPorNombre.get(nombreArtista);

            if (artista == null || artista.getId() == null) {
                throw new IllegalStateException("No se encontró el artista: " + nombreArtista);
            }

            String nombreAlbum = dato[1];
            String portadaURL = dato[2];
            LocalDate fechaLanzamiento = LocalDate.parse(dato[3]);
            GeneroMusicalEnum genero = GeneroMusicalEnum.valueOf(dato[4]);

            AlbumEntidad album = new AlbumEntidad(artista.getId(), nombreAlbum, portadaURL, fechaLanzamiento, genero);
            albumes.add(album);
        }

        return albumes;
    }
}
