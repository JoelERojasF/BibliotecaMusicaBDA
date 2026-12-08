/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import Entidades.AlbumEntidad;
import Entidades.CancionEntidad;
import Enums.GeneroMusicalEnum;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author urias
 */
public class DatosCancionesIniciales {

    private DatosCancionesIniciales() {
    }

    public static List<CancionEntidad> crear(List<AlbumEntidad> albumes) {
        if (albumes == null || albumes.size() != 60) {
            throw new IllegalArgumentException("Se necesitan los 60 álbumes cargados para crear las canciones.");
        }

        String[][] datos = {
            {"0", "Amanecer", "195", "1", "INDIE"},
            {"0", "Brisa", "210", "2", "INDIE"},
            {"0", "Tarde tranquila", "180", "3", "INDIE"},
            {"1", "Faroles", "224", "1", "INDIE"},
            {"1", "Lluvia suave", "188", "2", "INDIE"},
            {"1", "Hasta mañana", "202", "3", "INDIE"},
            {"2", "Despegar", "198", "1", "POP"},
            {"2", "Nuevos Aires", "215", "2", "POP"},
            {"2", "Sobre las nubes", "187", "3", "POP"},
            {"3", "Dos caminos", "205", "1", "POP"},
            {"3", "Sin fronteras", "220", "2", "POP"},
            {"3", "Volver a empezar", "192", "3", "POP"},
            {"4", "Azul profundo", "190", "1", "POP"},
            {"4", "Rojo pasión", "212", "2", "POP"},
            {"4", "Amarillo", "184", "3", "POP"},
            {"5", "Latidos", "201", "1", "POP"},
            {"5", "Recuerdos", "218", "2", "POP"},
            {"5", "Lo que queda", "193", "3", "POP"},
            {"6", "Carretera", "230", "1", "ROCK"},
            {"6", "Motor encendido", "215", "2", "ROCK"},
            {"6", "Destino final", "245", "3", "ROCK"},
            {"7", "Perdido", "205", "1", "ROCK"},
            {"7", "En la oscuridad", "238", "2", "ROCK"},
            {"7", "Otra oportunidad", "210", "3", "ROCK"},
            {"8", "Fotografías", "188", "1", "INDIE"},
            {"8", "Un café contigo", "202", "2", "INDIE"},
            {"8", "Domingo", "176", "3", "INDIE"},
            {"9", "Reloj detenido", "210", "1", "INDIE"},
            {"9", "Ayer", "195", "2", "INDIE"},
            {"9", "El último recuerdo", "220", "3", "INDIE"},
            {"10", "Conexión", "240", "1", "ELECTRONICA"},
            {"10", "Máquina de sueños", "225", "2", "ELECTRONICA"},
            {"10", "Pulso digital", "255", "3", "ELECTRONICA"},
            {"11", "Onda expansiva", "218", "1", "ELECTRONICA"},
            {"11", "Sincronía", "235", "2", "ELECTRONICA"},
            {"11", "Apagar las luces", "250", "3", "ELECTRONICA"},
            {"12", "Piano azul", "230", "1", "JAZZ"},
            {"12", "Luna llena", "245", "2", "JAZZ"},
            {"12", "Improvisación", "260", "3", "JAZZ"},
            {"13", "Gotas de lluvia", "215", "1", "JAZZ"},
            {"13", "Calle vacía", "238", "2", "JAZZ"},
            {"13", "Último acorde", "252", "3", "JAZZ"},
            {"14", "Grito interior", "225", "1", "ROCK"},
            {"14", "Sin palabras", "210", "2", "ROCK"},
            {"14", "Despertar", "240", "3", "ROCK"},
            {"15", "Volver al inicio", "218", "1", "ROCK"},
            {"15", "Sin temor", "230", "2", "ROCK"},
            {"15", "El camino", "205", "3", "ROCK"},
            {"16", "Alas de papel", "190", "1", "POP"},
            {"16", "Volar contigo", "205", "2", "POP"},
            {"16", "Jardín de colores", "185", "3", "POP"},
            {"17", "Primavera", "210", "1", "POP"},
            {"17", "Días cálidos", "195", "2", "POP"},
            {"17", "Renacer", "220", "3", "POP"},
            {"18", "Punto cardinal", "200", "1", "INDIE"},
            {"18", "Caminos cruzados", "215", "2", "INDIE"},
            {"18", "Norte", "185", "3", "INDIE"},
            {"19", "La distancia", "225", "1", "INDIE"},
            {"19", "Horizonte", "210", "2", "INDIE"},
            {"19", "Regreso a casa", "235", "3", "INDIE"},
            {"20", "Reflejo", "195", "1", "RB"},
            {"20", "Otra versión", "220", "2", "RB"},
            {"20", "Miradas", "205", "3", "RB"},
            {"21", "Brillo propio", "210", "1", "RB"},
            {"21", "Sin miedo a amar", "225", "2", "RB"},
            {"21", "Mi verdad", "190", "3", "RB"},
            {"22", "Midnight Walk", "240", "1", "JAZZ"},
            {"22", "Blue Moon", "255", "2", "JAZZ"},
            {"22", "Last Drink", "225", "3", "JAZZ"},
            {"23", "Una taza más", "215", "1", "JAZZ"},
            {"23", "Conversaciones", "235", "2", "JAZZ"},
            {"23", "A media noche", "250", "3", "JAZZ"},
            {"24", "Libre", "195", "1", "POP"},
            {"24", "Sin cadenas", "215", "2", "POP"},
            {"24", "Valiente", "200", "3", "POP"},
            {"25", "Hoy comienza", "210", "1", "POP"},
            {"25", "Un nuevo sol", "190", "2", "POP"},
            {"25", "Sin mirar atrás", "225", "3", "POP"},
            {"26", "Lo que quedó", "225", "1", "ROCK"},
            {"26", "Fuego apagado", "240", "2", "ROCK"},
            {"26", "Renacer del polvo", "215", "3", "ROCK"},
            {"27", "Truenos", "230", "1", "ROCK"},
            {"27", "Lluvia de fuego", "250", "2", "ROCK"},
            {"27", "Después del caos", "220", "3", "ROCK"},
            {"28", "Nieve y pétalos", "190", "1", "INDIE"},
            {"28", "Frío en abril", "205", "2", "INDIE"},
            {"28", "Flor de hielo", "185", "3", "INDIE"},
            {"29", "Puerta abierta", "215", "1", "INDIE"},
            {"29", "Más allá", "200", "2", "INDIE"},
            {"29", "Nuevo amanecer", "225", "3", "INDIE"},
            {"30", "Ecos en la ciudad", "240", "1", "ROCK_ALTERNATIVO"},
            {"30", "Asfalto", "215", "2", "ROCK_ALTERNATIVO"},
            {"30", "Último tren", "252", "3", "ROCK_ALTERNATIVO"},
            {"31", "Chispa", "201", "1", "ROCK_ALTERNATIVO"},
            {"31", "Neblina", "228", "2", "ROCK_ALTERNATIVO"},
            {"31", "Horizonte rojo", "235", "3", "ROCK_ALTERNATIVO"},
            {"32", "Nubes viajeras", "200", "1", "INDIE"},
            {"32", "Cielo abierto", "215", "2", "INDIE"},
            {"32", "Viento del sur", "190", "3", "INDIE"},
            {"33", "Más lejos", "225", "1", "INDIE"},
            {"33", "Sin final", "210", "2", "INDIE"},
            {"33", "El último cielo", "230", "3", "INDIE"},
            {"34", "Sin gravedad", "225", "1", "ROCK"},
            {"34", "Al borde", "240", "2", "ROCK"},
            {"34", "Descontrol", "215", "3", "ROCK"},
            {"35", "Atracción", "230", "1", "ROCK"},
            {"35", "Órbita", "245", "2", "ROCK"},
            {"35", "Caer contigo", "210", "3", "ROCK"},
            {"36", "Descarga", "240", "1", "ELECTRONICA"},
            {"36", "Voltaje", "225", "2", "ELECTRONICA"},
            {"36", "Energía nocturna", "255", "3", "ELECTRONICA"},
            {"37", "Modo avión", "220", "1", "ELECTRONICA"},
            {"37", "Silencio digital", "235", "2", "ELECTRONICA"},
            {"37", "Reiniciar", "250", "3", "ELECTRONICA"},
            {"38", "Maletas listas", "200", "1", "POP"},
            {"38", "Estación central", "215", "2", "POP"},
            {"38", "Vagón vacío", "190", "3", "POP"},
            {"39", "Última parada", "225", "1", "POP"},
            {"39", "Carreteras nuevas", "210", "2", "POP"},
            {"39", "Llegar a casa", "230", "3", "POP"},
            {"40", "Sin control", "230", "1", "ROCK"},
            {"40", "Animal", "245", "2", "ROCK"},
            {"40", "Piel de acero", "220", "3", "ROCK"},
            {"41", "Explosión", "235", "1", "ROCK"},
            {"41", "Romper las reglas", "250", "2", "ROCK"},
            {"41", "Último golpe", "225", "3", "ROCK"},
            {"42", "En la penumbra", "230", "1", "ROCK_ALTERNATIVO"},
            {"42", "Espectros", "245", "2", "ROCK_ALTERNATIVO"},
            {"42", "Noche eterna", "220", "3", "ROCK_ALTERNATIVO"},
            {"43", "Sangre y fuego", "235", "1", "ROCK_ALTERNATIVO"},
            {"43", "Llamas", "250", "2", "ROCK_ALTERNATIVO"},
            {"43", "Después del fuego", "225", "3", "ROCK_ALTERNATIVO"},
            {"44", "Agua salada", "195", "1", "INDIE"},
            {"44", "Arena", "210", "2", "INDIE"},
            {"44", "Olas tranquilas", "185", "3", "INDIE"},
            {"45", "Mar profundo", "220", "1", "INDIE"},
            {"45", "Navegantes", "205", "2", "INDIE"},
            {"45", "La última ola", "230", "3", "INDIE"},
            {"46", "Ciudad brillante", "230", "1", "ELECTRONICA"},
            {"46", "Luces de neón", "245", "2", "ELECTRONICA"},
            {"46", "Noche sintética", "220", "3", "ELECTRONICA"},
            {"47", "Latido eléctrico", "235", "1", "ELECTRONICA"},
            {"47", "Ritmo artificial", "250", "2", "ELECTRONICA"},
            {"47", "Bajo la luz", "225", "3", "ELECTRONICA"},
            {"48", "Pueblo fantasma", "230", "1", "ROCK"},
            {"48", "Caminante", "215", "2", "ROCK"},
            {"48", "Sin hogar", "245", "3", "ROCK"},
            {"49", "Cruce de caminos", "220", "1", "ROCK"},
            {"49", "Polvo en los zapatos", "235", "2", "ROCK"},
            {"49", "Sin destino", "210", "3", "ROCK"},
            {"50", "Piezas de cristal", "195", "1", "POP"},
            {"50", "Rompecabezas", "210", "2", "POP"},
            {"50", "Mil colores", "185", "3", "POP"},
            {"51", "Cristal", "215", "1", "POP"},
            {"51", "A través de ti", "200", "2", "POP"},
            {"51", "Reflejos de luz", "225", "3", "POP"},
            {"52", "Interferencia", "230", "1", "ROCK_ALTERNATIVO"},
            {"52", "Estática", "245", "2", "ROCK_ALTERNATIVO"},
            {"52", "Sin señal", "220", "3", "ROCK_ALTERNATIVO"},
            {"53", "Código perdido", "235", "1", "ROCK_ALTERNATIVO"},
            {"53", "Mensaje oculto", "250", "2", "ROCK_ALTERNATIVO"},
            {"53", "Frecuencia perdida", "225", "3", "ROCK_ALTERNATIVO"},
            {"54", "Entre las flores", "190", "1", "INDIE"},
            {"54", "Mariposas nocturnas", "205", "2", "INDIE"},
            {"54", "Raíces", "185", "3", "INDIE"},
            {"55", "Noche plateada", "215", "1", "INDIE"},
            {"55", "Sueños de jardín", "200", "2", "INDIE"},
            {"55", "Bajo las estrellas", "225", "3", "INDIE"},
            {"56", "Señal de entrada", "240", "1", "ELECTRONICA"},
            {"56", "Vibración", "225", "2", "ELECTRONICA"},
            {"56", "Eco digital", "255", "3", "ELECTRONICA"},
            {"57", "Reverberación", "220", "1", "ELECTRONICA"},
            {"57", "Onda sonora", "235", "2", "ELECTRONICA"},
            {"57", "Última frecuencia", "250", "3", "ELECTRONICA"},
            {"58", "Sol de agosto", "230", "1", "ROCK"},
            {"58", "Arena caliente", "215", "2", "ROCK"},
            {"58", "Adiós al verano", "245", "3", "ROCK"},
            {"59", "Cielo nublado", "220", "1", "ROCK"},
            {"59", "Última llamada", "235", "2", "ROCK"},
            {"59", "Cuando todo termine", "250", "3", "ROCK"}
        };

        List<CancionEntidad> canciones = new ArrayList<>();

        for (String[] dato : datos) {
            int indiceAlbum = Integer.parseInt(dato[0]);
            AlbumEntidad album = albumes.get(indiceAlbum);

            if (album == null || album.getId() == null) {
                throw new IllegalStateException("El álbum en la posición " + indiceAlbum + " no tiene identificador.");
            }

            String nombreCancion = dato[1];
            int duracion = Integer.parseInt(dato[2]);
            int numeroPista = Integer.parseInt(dato[3]);
            GeneroMusicalEnum genero = GeneroMusicalEnum.valueOf(dato[4]);

            CancionEntidad cancion = new CancionEntidad(album.getId(), nombreCancion, numeroPista, duracion, genero);
            canciones.add(cancion);
        }

        return canciones;
    }
}
