/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import Entidades.ArtistaEntidad;
import Entidades.IntegranteEntidad;
import Enums.GeneroMusicalEnum;
import Enums.TipoArtistaEnum;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author urias
 */
public class DatosArtistasIniciales {

    private DatosArtistasIniciales() {
    }

    public static List<ArtistaEntidad> crear() {
        List<ArtistaEntidad> artistas = new ArrayList<>();

        // Solistas
        artistas.add(new ArtistaEntidad("Valeria Solís", "/imagenes/artistas/valeria.jpg", GeneroMusicalEnum.INDIE, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Mateo Rivas", "/imagenes/artistas/mateo.jpg", GeneroMusicalEnum.POP, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Camila Torres", "/imagenes/artistas/camila.jpg", GeneroMusicalEnum.POP, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Daniel Cruz", "/imagenes/artistas/daniel.jpg", GeneroMusicalEnum.ROCK, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Sofía Navarro", "/imagenes/artistas/sofia.jpg", GeneroMusicalEnum.INDIE, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Adrián Vega", "/imagenes/artistas/adrian.jpg", GeneroMusicalEnum.ELECTRONICA, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Lucía Montes", "/imagenes/artistas/lucia.jpg", GeneroMusicalEnum.JAZZ, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Emilio Santos", "/imagenes/artistas/emilio.jpg", GeneroMusicalEnum.ROCK, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Mariana León", "/imagenes/artistas/mariana.jpg", GeneroMusicalEnum.POP, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Nicolás Fuentes", "/imagenes/artistas/nicolas.jpg", GeneroMusicalEnum.INDIE, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Isabella Reyes", "/imagenes/artistas/isabella.jpg", GeneroMusicalEnum.RB, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Gabriel Molina", "/imagenes/artistas/gabriel.jpg", GeneroMusicalEnum.JAZZ, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Renata Castillo", "/imagenes/artistas/renata.jpg", GeneroMusicalEnum.POP, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Sebastián Luna", "/imagenes/artistas/sebastian.jpg", GeneroMusicalEnum.ROCK, TipoArtistaEnum.SOLISTA, new ArrayList<>()));
        artistas.add(new ArtistaEntidad("Elena Vargas", "/imagenes/artistas/elena.jpg", GeneroMusicalEnum.INDIE, TipoArtistaEnum.SOLISTA, new ArrayList<>()));

        // Bandas
        artistas.add(new ArtistaEntidad("Los Ecos del Norte", "/imagenes/artistas/los_ecos.jpg", GeneroMusicalEnum.ROCK_ALTERNATIVO, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Carlos Mendoza", "Vocalista", LocalDate.of(2019, 3, 15), null, true),
                new IntegranteEntidad("Lucía Herrera", "Batería", LocalDate.of(2020, 1, 10), LocalDate.of(2024, 8, 20), false)
        )));

        artistas.add(new ArtistaEntidad("Horizonte Azul", "/imagenes/artistas/horizonte.jpg", GeneroMusicalEnum.INDIE, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Andrés Ramírez", "Vocalista", LocalDate.of(2019, 5, 12), null, true),
                new IntegranteEntidad("Paola Jiménez", "Guitarra", LocalDate.of(2020, 2, 10), null, true)
        )));

        artistas.add(new ArtistaEntidad("Vértigo", "/imagenes/artistas/vertigo.jpg", GeneroMusicalEnum.ROCK, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Diego Flores", "Vocalista", LocalDate.of(2018, 6, 20), null, true),
                new IntegranteEntidad("Valentina Rojas", "Batería", LocalDate.of(2019, 4, 15), null, true)
        )));

        artistas.add(new ArtistaEntidad("Luna Eléctrica", "/imagenes/artistas/luna.jpg", GeneroMusicalEnum.ELECTRONICA, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Fernando Ortiz", "Teclado", LocalDate.of(2020, 1, 15), null, true),
                new IntegranteEntidad("Natalia Campos", "Batería", LocalDate.of(2020, 3, 20), null, true)
        )));

        artistas.add(new ArtistaEntidad("Los Viajeros", "/imagenes/artistas/viajeros.jpg", GeneroMusicalEnum.POP, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Ricardo Medina", "Vocalista", LocalDate.of(2019, 7, 10), null, true),
                new IntegranteEntidad("Daniela Silva", "Guitarra", LocalDate.of(2021, 2, 5), null, true)
        )));

        artistas.add(new ArtistaEntidad("Ritmo Salvaje", "/imagenes/artistas/ritmo.jpg", GeneroMusicalEnum.ROCK, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Javier Romero", "Bajo", LocalDate.of(2018, 9, 12), null, true),
                new IntegranteEntidad("Andrea Castillo", "Batería", LocalDate.of(2019, 1, 18), null, true)
        )));

        artistas.add(new ArtistaEntidad("Niebla Roja", "/imagenes/artistas/niebla.jpg", GeneroMusicalEnum.ROCK_ALTERNATIVO, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Manuel Navarro", "Guitarra", LocalDate.of(2019, 2, 14), null, true),
                new IntegranteEntidad("Gabriela Cruz", "Teclado", LocalDate.of(2020, 6, 1), null, true)
        )));

        artistas.add(new ArtistaEntidad("Mar Abierto", "/imagenes/artistas/mar.jpg", GeneroMusicalEnum.INDIE, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Santiago Vega", "Vocalista", LocalDate.of(2019, 8, 20), null, true),
                new IntegranteEntidad("Mariana Fuentes", "Bajo", LocalDate.of(2020, 3, 15), null, true)
        )));

        artistas.add(new ArtistaEntidad("Neón", "/imagenes/artistas/neon.jpg", GeneroMusicalEnum.ELECTRONICA, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Alejandro Reyes", "Teclado", LocalDate.of(2020, 5, 10), null, true),
                new IntegranteEntidad("Camila Santos", "Guitarra", LocalDate.of(2021, 1, 15), null, true)
        )));

        artistas.add(new ArtistaEntidad("Los Errantes", "/imagenes/artistas/errantes.jpg", GeneroMusicalEnum.ROCK, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Roberto Luna", "Vocalista", LocalDate.of(2018, 4, 12), null, true),
                new IntegranteEntidad("Isabel Torres", "Batería", LocalDate.of(2019, 9, 20), null, true)
        )));

        artistas.add(new ArtistaEntidad("Prisma", "/imagenes/artistas/prisma.jpg", GeneroMusicalEnum.POP, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Eduardo Molina", "Guitarra", LocalDate.of(2020, 2, 10), null, true),
                new IntegranteEntidad("Sofía Vargas", "Bajo", LocalDate.of(2020, 6, 15), null, true)
        )));

        artistas.add(new ArtistaEntidad("Frecuencia Cero", "/imagenes/artistas/frecuencia.jpg", GeneroMusicalEnum.ROCK_ALTERNATIVO, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Pablo León", "Vocalista", LocalDate.of(2019, 4, 12), null, true),
                new IntegranteEntidad("Renata Morales", "Teclado", LocalDate.of(2020, 7, 10), null, true)
        )));

        artistas.add(new ArtistaEntidad("Jardín Lunar", "/imagenes/artistas/jardin.jpg", GeneroMusicalEnum.INDIE, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Arturo Rivas", "Batería", LocalDate.of(2019, 2, 20), null, true),
                new IntegranteEntidad("Elena Paredes", "Guitarra", LocalDate.of(2020, 5, 12), null, true)
        )));

        artistas.add(new ArtistaEntidad("Código Sonoro", "/imagenes/artistas/codigo.jpg", GeneroMusicalEnum.ELECTRONICA, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Tomás Aguilar", "Bajo", LocalDate.of(2019, 6, 10), null, true),
                new IntegranteEntidad("Julia Méndez", "Teclado", LocalDate.of(2020, 8, 15), null, true)
        )));

        artistas.add(new ArtistaEntidad("Los Últimos Días", "/imagenes/artistas/ultimos.jpg", GeneroMusicalEnum.ROCK, TipoArtistaEnum.BANDA, Arrays.asList(
                new IntegranteEntidad("Iván Salazar", "Vocalista", LocalDate.of(2018, 11, 10), null, true),
                new IntegranteEntidad("Claudia Herrera", "Guitarra", LocalDate.of(2019, 12, 1), null, true)
        )));

        return artistas;
    }
}
