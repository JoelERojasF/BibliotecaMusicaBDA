
const resArtistas = db.artistas.insertMany([

    // =====================================
    // ARTISTAS SOLISTAS (15)
    // =====================================

    {
        nombre: "Valeria Solís",
        imagen: "/imagenes/artistas/valeria.jpg",
        generoMusical: "INDIE",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Mateo Rivas",
        imagen: "/imagenes/artistas/mateo.jpg",
        generoMusical: "POP",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Camila Torres",
        imagen: "/imagenes/artistas/camila.jpg",
        generoMusical: "POP",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Daniel Cruz",
        imagen: "/imagenes/artistas/daniel.jpg",
        generoMusical: "ROCK",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Sofía Navarro",
        imagen: "/imagenes/artistas/sofia.jpg",
        generoMusical: "INDIE",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Adrián Vega",
        imagen: "/imagenes/artistas/adrian.jpg",
        generoMusical: "ELECTRONICA",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Lucía Montes",
        imagen: "/imagenes/artistas/lucia.jpg",
        generoMusical: "JAZZ",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Emilio Santos",
        imagen: "/imagenes/artistas/emilio.jpg",
        generoMusical: "ROCK",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Mariana León",
        imagen: "/imagenes/artistas/mariana.jpg",
        generoMusical: "POP",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Nicolás Fuentes",
        imagen: "/imagenes/artistas/nicolas.jpg",
        generoMusical: "INDIE",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Isabella Reyes",
        imagen: "/imagenes/artistas/isabella.jpg",
        generoMusical: "RB",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Gabriel Molina",
        imagen: "/imagenes/artistas/gabriel.jpg",
        generoMusical: "JAZZ",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Renata Castillo",
        imagen: "/imagenes/artistas/renata.jpg",
        generoMusical: "POP",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Sebastián Luna",
        imagen: "/imagenes/artistas/sebastian.jpg",
        generoMusical: "ROCK",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Elena Vargas",
        imagen: "/imagenes/artistas/elena.jpg",
        generoMusical: "INDIE",
        tipo: "SOLISTA",
        integrantes: []
    },

    // =====================================
    // ARTISTAS DE BANDAS (15)
    // =====================================

    {
        nombre: "Los Ecos del Norte",
        imagen: "/imagenes/artistas/los_ecos.jpg",
        generoMusical: "ROCK_ALTERNATIVO",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Carlos Mendoza",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-03-15"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Lucía Herrera",
                rol: "Batería",
                fechaIngreso: new Date("2020-01-10"),
                fechaSalida: new Date("2024-08-20"),
                activo: false
            }
        ]
    },
    {
        nombre: "Horizonte Azul",
        imagen: "/imagenes/artistas/horizonte.jpg",
        generoMusical: "INDIE",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Andrés Ramírez",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-05-12"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Paola Jiménez",
                rol: "Guitarra",
                fechaIngreso: new Date("2020-02-10"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Vértigo",
        imagen: "/imagenes/artistas/vertigo.jpg",
        generoMusical: "ROCK",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Diego Flores",
                rol: "Vocalista",
                fechaIngreso: new Date("2018-06-20"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Valentina Rojas",
                rol: "Batería",
                fechaIngreso: new Date("2019-04-15"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Luna Eléctrica",
        imagen: "/imagenes/artistas/luna.jpg",
        generoMusical: "ELECTRONICA",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Fernando Ortiz",
                rol: "Teclado",
                fechaIngreso: new Date("2020-01-15"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Natalia Campos",
                rol: "Batería",
                fechaIngreso: new Date("2020-03-20"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Los Viajeros",
        imagen: "/imagenes/artistas/viajeros.jpg",
        generoMusical: "POP",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Ricardo Medina",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-07-10"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Daniela Silva",
                rol: "Guitarra",
                fechaIngreso: new Date("2021-02-05"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Ritmo Salvaje",
        imagen: "/imagenes/artistas/ritmo.jpg",
        generoMusical: "ROCK",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Javier Romero",
                rol: "Bajo",
                fechaIngreso: new Date("2018-09-12"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Andrea Castillo",
                rol: "Batería",
                fechaIngreso: new Date("2019-01-18"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Niebla Roja",
        imagen: "/imagenes/artistas/niebla.jpg",
        generoMusical: "ROCK_ALTERNATIVO",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Manuel Navarro",
                rol: "Guitarra",
                fechaIngreso: new Date("2019-02-14"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Gabriela Cruz",
                rol: "Teclado",
                fechaIngreso: new Date("2020-06-01"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Mar Abierto",
        imagen: "/imagenes/artistas/mar.jpg",
        generoMusical: "INDIE",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Santiago Vega",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-08-20"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Mariana Fuentes",
                rol: "Bajo",
                fechaIngreso: new Date("2020-03-15"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Neón",
        imagen: "/imagenes/artistas/neon.jpg",
        generoMusical: "ELECTRONICA",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Alejandro Reyes",
                rol: "Teclado",
                fechaIngreso: new Date("2020-05-10"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Camila Santos",
                rol: "Guitarra",
                fechaIngreso: new Date("2021-01-15"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Los Errantes",
        imagen: "/imagenes/artistas/errantes.jpg",
        generoMusical: "ROCK",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Roberto Luna",
                rol: "Vocalista",
                fechaIngreso: new Date("2018-04-12"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Isabel Torres",
                rol: "Batería",
                fechaIngreso: new Date("2019-09-20"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Prisma",
        imagen: "/imagenes/artistas/prisma.jpg",
        generoMusical: "POP",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Eduardo Molina",
                rol: "Guitarra",
                fechaIngreso: new Date("2020-02-10"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Sofía Vargas",
                rol: "Bajo",
                fechaIngreso: new Date("2020-06-15"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Frecuencia Cero",
        imagen: "/imagenes/artistas/frecuencia.jpg",
        generoMusical: "ROCK_ALTERNATIVO",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Pablo León",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-04-12"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Renata Morales",
                rol: "Teclado",
                fechaIngreso: new Date("2020-07-10"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Jardín Lunar",
        imagen: "/imagenes/artistas/jardin.jpg",
        generoMusical: "INDIE",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Arturo Rivas",
                rol: "Batería",
                fechaIngreso: new Date("2019-02-20"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Elena Paredes",
                rol: "Guitarra",
                fechaIngreso: new Date("2020-05-12"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Código Sonoro",
        imagen: "/imagenes/artistas/codigo.jpg",
        generoMusical: "ELECTRONICA",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Tomás Aguilar",
                rol: "Bajo",
                fechaIngreso: new Date("2019-06-10"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Julia Méndez",
                rol: "Teclado",
                fechaIngreso: new Date("2020-08-15"),
                fechaSalida: null,
                activo: true
            }
        ]
    },
    {
        nombre: "Los Últimos Días",
        imagen: "/imagenes/artistas/ultimos.jpg",
        generoMusical: "ROCK",
        tipo: "BANDA",
        integrantes: [
            {
                nombreCompleto: "Iván Salazar",
                rol: "Vocalista",
                fechaIngreso: new Date("2018-11-10"),
                fechaSalida: null,
                activo: true
            },
            {
                nombreCompleto: "Claudia Herrera",
                rol: "Guitarra",
                fechaIngreso: new Date("2019-12-01"),
                fechaSalida: null,
                activo: true
            }
        ]
    }

]);

const idsArtistas = resArtistas.insertedIds;


const resAlbumes = db.albumes.insertMany([

    // VALERIA SOLÍS
    {
        artistaId: idsArtistas[0],
        nombreArtista: "Valeria Solís",
        nombre: "Días de Sol",
        fechaLanzamiento: new Date("2022-04-12"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/dias_de_sol.jpg"
    },
    {
        artistaId: idsArtistas[0],
        nombreArtista: "Valeria Solís",
        nombre: "Noches de Abril",
        fechaLanzamiento: new Date("2024-02-20"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/noches_de_abril.jpg"
    },

    // MATEO RIVAS
    {
        artistaId: idsArtistas[1],
        nombreArtista: "Mateo Rivas",
        nombre: "Primer Vuelo",
        fechaLanzamiento: new Date("2021-03-15"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/primer_vuelo.jpg"
    },
    {
        artistaId: idsArtistas[1],
        nombreArtista: "Mateo Rivas",
        nombre: "Entre Mundos",
        fechaLanzamiento: new Date("2023-07-20"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/entre_mundos.jpg"
    },

    // CAMILA TORRES
    {
        artistaId: idsArtistas[2],
        nombreArtista: "Camila Torres",
        nombre: "Colores del Alma",
        fechaLanzamiento: new Date("2020-05-10"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/colores_del_alma.jpg"
    },
    {
        artistaId: idsArtistas[2],
        nombreArtista: "Camila Torres",
        nombre: "Ecos del Corazón",
        fechaLanzamiento: new Date("2023-09-18"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/ecos_del_corazon.jpg"
    },

    // DANIEL CRUZ
    {
        artistaId: idsArtistas[3],
        nombreArtista: "Daniel Cruz",
        nombre: "Kilómetros",
        fechaLanzamiento: new Date("2021-02-14"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/kilometros.jpg"
    },
    {
        artistaId: idsArtistas[3],
        nombreArtista: "Daniel Cruz",
        nombre: "Sin Dirección",
        fechaLanzamiento: new Date("2024-06-12"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/sin_direccion.jpg"
    },

    // SOFÍA NAVARRO
    {
        artistaId: idsArtistas[4],
        nombreArtista: "Sofía Navarro",
        nombre: "Pequeños Instantes",
        fechaLanzamiento: new Date("2022-01-20"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/pequenos_instantes.jpg"
    },
    {
        artistaId: idsArtistas[4],
        nombreArtista: "Sofía Navarro",
        nombre: "Tiempo Perdido",
        fechaLanzamiento: new Date("2024-04-10"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/tiempo_perdido.jpg"
    },

    // ADRIÁN VEGA
    {
        artistaId: idsArtistas[5],
        nombreArtista: "Adrián Vega",
        nombre: "Circuitos",
        fechaLanzamiento: new Date("2021-08-15"),
        generoMusical: "ELECTRONICA",
        imagenPortada: "/imagenes/albumes/circuitos.jpg"
    },
    {
        artistaId: idsArtistas[5],
        nombreArtista: "Adrián Vega",
        nombre: "Frecuencia",
        fechaLanzamiento: new Date("2023-11-12"),
        generoMusical: "ELECTRONICA",
        imagenPortada: "/imagenes/albumes/frecuencia.jpg"
    },

    // LUCÍA MONTES
    {
        artistaId: idsArtistas[6],
        nombreArtista: "Lucía Montes",
        nombre: "Melodías de Medianoche",
        fechaLanzamiento: new Date("2020-10-10"),
        generoMusical: "JAZZ",
        imagenPortada: "/imagenes/albumes/melodias_medianoche.jpg"
    },
    {
        artistaId: idsArtistas[6],
        nombreArtista: "Lucía Montes",
        nombre: "Jazz en la Lluvia",
        fechaLanzamiento: new Date("2023-05-20"),
        generoMusical: "JAZZ",
        imagenPortada: "/imagenes/albumes/jazz_lluvia.jpg"
    },

    // EMILIO SANTOS
    {
        artistaId: idsArtistas[7],
        nombreArtista: "Emilio Santos",
        nombre: "Voces del Silencio",
        fechaLanzamiento: new Date("2021-04-15"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/voces_silencio.jpg"
    },
    {
        artistaId: idsArtistas[7],
        nombreArtista: "Emilio Santos",
        nombre: "Punto de Partida",
        fechaLanzamiento: new Date("2024-08-10"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/punto_partida.jpg"
    },

    // MARIANA LEÓN
    {
        artistaId: idsArtistas[8],
        nombreArtista: "Mariana León",
        nombre: "Mariposas",
        fechaLanzamiento: new Date("2020-06-12"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/mariposas.jpg"
    },
    {
        artistaId: idsArtistas[8],
        nombreArtista: "Mariana León",
        nombre: "Después del Invierno",
        fechaLanzamiento: new Date("2023-10-15"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/despues_invierno.jpg"
    },

    // NICOLÁS FUENTES
    {
        artistaId: idsArtistas[9],
        nombreArtista: "Nicolás Fuentes",
        nombre: "Mapas",
        fechaLanzamiento: new Date("2021-07-10"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/mapas.jpg"
    },
    {
        artistaId: idsArtistas[9],
        nombreArtista: "Nicolás Fuentes",
        nombre: "Lugares Lejanos",
        fechaLanzamiento: new Date("2024-01-20"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/lugares_lejanos.jpg"
    },

    // ISABELLA REYES
    {
        artistaId: idsArtistas[10],
        nombreArtista: "Isabella Reyes",
        nombre: "Espejos",
        fechaLanzamiento: new Date("2020-09-12"),
        generoMusical: "RB",
        imagenPortada: "/imagenes/albumes/espejos.jpg"
    },
    {
        artistaId: idsArtistas[10],
        nombreArtista: "Isabella Reyes",
        nombre: "Luz Interior",
        fechaLanzamiento: new Date("2023-12-10"),
        generoMusical: "RB",
        imagenPortada: "/imagenes/albumes/luz_interior.jpg"
    },

    // GABRIEL MOLINA
    {
        artistaId: idsArtistas[11],
        nombreArtista: "Gabriel Molina",
        nombre: "Blue Nights",
        fechaLanzamiento: new Date("2021-05-15"),
        generoMusical: "JAZZ",
        imagenPortada: "/imagenes/albumes/blue_nights.jpg"
    },
    {
        artistaId: idsArtistas[11],
        nombreArtista: "Gabriel Molina",
        nombre: "Café y Jazz",
        fechaLanzamiento: new Date("2024-02-12"),
        generoMusical: "JAZZ",
        imagenPortada: "/imagenes/albumes/cafe_jazz.jpg"
    },

    // RENATA CASTILLO
    {
        artistaId: idsArtistas[12],
        nombreArtista: "Renata Castillo",
        nombre: "Sin Miedo",
        fechaLanzamiento: new Date("2020-04-20"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/sin_miedo.jpg"
    },
    {
        artistaId: idsArtistas[12],
        nombreArtista: "Renata Castillo",
        nombre: "Nuevos Comienzos",
        fechaLanzamiento: new Date("2023-08-15"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/nuevos_comienzos.jpg"
    },

    // SEBASTIÁN LUNA
    {
        artistaId: idsArtistas[13],
        nombreArtista: "Sebastián Luna",
        nombre: "Cenizas",
        fechaLanzamiento: new Date("2021-01-15"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/cenizas.jpg"
    },
    {
        artistaId: idsArtistas[13],
        nombreArtista: "Sebastián Luna",
        nombre: "Tormenta",
        fechaLanzamiento: new Date("2024-05-20"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/tormenta.jpg"
    },

    // ELENA VARGAS
    {
        artistaId: idsArtistas[14],
        nombreArtista: "Elena Vargas",
        nombre: "Flores de Invierno",
        fechaLanzamiento: new Date("2020-11-10"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/flores_invierno.jpg"
    },
    {
        artistaId: idsArtistas[14],
        nombreArtista: "Elena Vargas",
        nombre: "El Otro Lado",
        fechaLanzamiento: new Date("2023-06-15"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/el_otro_lado.jpg"
    },

    // LOS ECOS DEL NORTE
    {
        artistaId: idsArtistas[15],
        nombreArtista: "Los Ecos del Norte",
        nombre: "Luces de Medianoche",
        fechaLanzamiento: new Date("2020-11-01"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortada: "/imagenes/albumes/luces_medianoche.jpg"
    },
    {
        artistaId: idsArtistas[15],
        nombreArtista: "Los Ecos del Norte",
        nombre: "Fuego y Niebla",
        fechaLanzamiento: new Date("2023-06-14"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortada: "/imagenes/albumes/fuego_niebla.jpg"
    },

    // HORIZONTE AZUL
    {
        artistaId: idsArtistas[16],
        nombreArtista: "Horizonte Azul",
        nombre: "Cielos Lejanos",
        fechaLanzamiento: new Date("2021-02-10"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/cielos_lejanos.jpg"
    },
    {
        artistaId: idsArtistas[16],
        nombreArtista: "Horizonte Azul",
        nombre: "Horizonte Infinito",
        fechaLanzamiento: new Date("2024-03-15"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/horizonte_infinito.jpg"
    },

    // VÉRTIGO
    {
        artistaId: idsArtistas[17],
        nombreArtista: "Vértigo",
        nombre: "Caída Libre",
        fechaLanzamiento: new Date("2020-07-20"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/caida_libre.jpg"
    },
    {
        artistaId: idsArtistas[17],
        nombreArtista: "Vértigo",
        nombre: "Gravedad",
        fechaLanzamiento: new Date("2023-10-10"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/gravedad.jpg"
    },

    // LUNA ELÉCTRICA
    {
        artistaId: idsArtistas[18],
        nombreArtista: "Luna Eléctrica",
        nombre: "Electricidad",
        fechaLanzamiento: new Date("2021-04-15"),
        generoMusical: "ELECTRONICA",
        imagenPortada: "/imagenes/albumes/electricidad.jpg"
    },
    {
        artistaId: idsArtistas[18],
        nombreArtista: "Luna Eléctrica",
        nombre: "Desconexión",
        fechaLanzamiento: new Date("2024-07-20"),
        generoMusical: "ELECTRONICA",
        imagenPortada: "/imagenes/albumes/desconexion.jpg"
    },

    // LOS VIAJEROS
    {
        artistaId: idsArtistas[19],
        nombreArtista: "Los Viajeros",
        nombre: "Rutas Perdidas",
        fechaLanzamiento: new Date("2020-03-12"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/rutas_perdidas.jpg"
    },
    {
        artistaId: idsArtistas[19],
        nombreArtista: "Los Viajeros",
        nombre: "Kilómetro Final",
        fechaLanzamiento: new Date("2023-09-20"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/kilometro_final.jpg"
    },

    // RITMO SALVAJE
    {
        artistaId: idsArtistas[20],
        nombreArtista: "Ritmo Salvaje",
        nombre: "Instinto",
        fechaLanzamiento: new Date("2021-01-10"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/instinto.jpg"
    },
    {
        artistaId: idsArtistas[20],
        nombreArtista: "Ritmo Salvaje",
        nombre: "Furia",
        fechaLanzamiento: new Date("2024-04-15"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/furia.jpg"
    },

    // NIEBLA ROJA
    {
        artistaId: idsArtistas[21],
        nombreArtista: "Niebla Roja",
        nombre: "Sombras",
        fechaLanzamiento: new Date("2020-06-20"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortada: "/imagenes/albumes/sombras.jpg"
    },
    {
        artistaId: idsArtistas[21],
        nombreArtista: "Niebla Roja",
        nombre: "Rojo Carmesí",
        fechaLanzamiento: new Date("2023-12-15"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortada: "/imagenes/albumes/rojo_carmesi.jpg"
    },

    // MAR ABIERTO
    {
        artistaId: idsArtistas[22],
        nombreArtista: "Mar Abierto",
        nombre: "Mareas",
        fechaLanzamiento: new Date("2021-06-10"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/mareas.jpg"
    },
    {
        artistaId: idsArtistas[22],
        nombreArtista: "Mar Abierto",
        nombre: "Océanos",
        fechaLanzamiento: new Date("2024-02-20"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/oceanos.jpg"
    },

    // NEÓN
    {
        artistaId: idsArtistas[23],
        nombreArtista: "Neón",
        nombre: "Luz Artificial",
        fechaLanzamiento: new Date("2020-08-15"),
        generoMusical: "ELECTRONICA",
        imagenPortada: "/imagenes/albumes/luz_artificial.jpg"
    },
    {
        artistaId: idsArtistas[23],
        nombreArtista: "Neón",
        nombre: "Pulsaciones",
        fechaLanzamiento: new Date("2023-11-10"),
        generoMusical: "ELECTRONICA",
        imagenPortada: "/imagenes/albumes/pulsaciones.jpg"
    },

    // LOS ERRANTES
    {
        artistaId: idsArtistas[24],
        nombreArtista: "Los Errantes",
        nombre: "Tierra Extraña",
        fechaLanzamiento: new Date("2021-05-20"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/tierra_extrana.jpg"
    },
    {
        artistaId: idsArtistas[24],
        nombreArtista: "Los Errantes",
        nombre: "Caminos",
        fechaLanzamiento: new Date("2024-06-10"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/caminos.jpg"
    },

    // PRISMA
    {
        artistaId: idsArtistas[25],
        nombreArtista: "Prisma",
        nombre: "Fragmentos",
        fechaLanzamiento: new Date("2020-04-12"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/fragmentos.jpg"
    },
    {
        artistaId: idsArtistas[25],
        nombreArtista: "Prisma",
        nombre: "Transparencia",
        fechaLanzamiento: new Date("2023-08-20"),
        generoMusical: "POP",
        imagenPortada: "/imagenes/albumes/transparencia.jpg"
    },

    // FRECUENCIA CERO
    {
        artistaId: idsArtistas[26],
        nombreArtista: "Frecuencia Cero",
        nombre: "Ruido Blanco",
        fechaLanzamiento: new Date("2021-09-10"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortada: "/imagenes/albumes/ruido_blanco.jpg"
    },
    {
        artistaId: idsArtistas[26],
        nombreArtista: "Frecuencia Cero",
        nombre: "Señales",
        fechaLanzamiento: new Date("2024-01-15"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortada: "/imagenes/albumes/senales.jpg"
    },

    // JARDÍN LUNAR
    {
        artistaId: idsArtistas[27],
        nombreArtista: "Jardín Lunar",
        nombre: "Jardines Secretos",
        fechaLanzamiento: new Date("2020-10-15"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/jardines_secretos.jpg"
    },
    {
        artistaId: idsArtistas[27],
        nombreArtista: "Jardín Lunar",
        nombre: "Luz de Luna",
        fechaLanzamiento: new Date("2023-05-10"),
        generoMusical: "INDIE",
        imagenPortada: "/imagenes/albumes/luz_de_luna.jpg"
    },

    // CÓDIGO SONORO
    {
        artistaId: idsArtistas[28],
        nombreArtista: "Código Sonoro",
        nombre: "Ondas",
        fechaLanzamiento: new Date("2021-07-15"),
        generoMusical: "ELECTRONICA",
        imagenPortada: "/imagenes/albumes/ondas.jpg"
    },
    {
        artistaId: idsArtistas[28],
        nombreArtista: "Código Sonoro",
        nombre: "Resonancia",
        fechaLanzamiento: new Date("2024-03-10"),
        generoMusical: "ELECTRONICA",
        imagenPortada: "/imagenes/albumes/resonancia.jpg"
    },

    // LOS ÚLTIMOS DÍAS
    {
        artistaId: idsArtistas[29],
        nombreArtista: "Los Últimos Días",
        nombre: "El Último Verano",
        fechaLanzamiento: new Date("2020-12-10"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/ultimo_verano.jpg"
    },
    {
        artistaId: idsArtistas[29],
        nombreArtista: "Los Últimos Días",
        nombre: "Días Grises",
        fechaLanzamiento: new Date("2023-10-20"),
        generoMusical: "ROCK",
        imagenPortada: "/imagenes/albumes/dias_grises.jpg"
    }

]);

const idsAlbumes = resAlbumes.insertedIds;


db.canciones.insertMany([

    // =====================================
    // VALERIA SOLÍS
    // =====================================

    // Días de Sol - idsAlbumes[0]
    {
        albumId: idsAlbumes[0],
        nombreAlbum: "Días de Sol",
        artistaId: idsArtistas[0],
        nombreArtista: "Valeria Solís",
        titulo: "Amanecer",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[0],
        nombreAlbum: "Días de Sol",
        artistaId: idsArtistas[0],
        nombreArtista: "Valeria Solís",
        titulo: "Brisa",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[0],
        nombreAlbum: "Días de Sol",
        artistaId: idsArtistas[0],
        nombreArtista: "Valeria Solís",
        titulo: "Tarde tranquila",
        duracionSegundos: 180,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Noches de Abril - idsAlbumes[1]
    {
        albumId: idsAlbumes[1],
        nombreAlbum: "Noches de Abril",
        artistaId: idsArtistas[0],
        nombreArtista: "Valeria Solís",
        titulo: "Faroles",
        duracionSegundos: 224,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[1],
        nombreAlbum: "Noches de Abril",
        artistaId: idsArtistas[0],
        nombreArtista: "Valeria Solís",
        titulo: "Lluvia suave",
        duracionSegundos: 188,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[1],
        nombreAlbum: "Noches de Abril",
        artistaId: idsArtistas[0],
        nombreArtista: "Valeria Solís",
        titulo: "Hasta mañana",
        duracionSegundos: 202,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // MATEO RIVAS
    // =====================================

    // Primer Vuelo - idsAlbumes[2]
    {
        albumId: idsAlbumes[2],
        nombreAlbum: "Primer Vuelo",
        artistaId: idsArtistas[1],
        nombreArtista: "Mateo Rivas",
        titulo: "Despegar",
        duracionSegundos: 198,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[2],
        nombreAlbum: "Primer Vuelo",
        artistaId: idsArtistas[1],
        nombreArtista: "Mateo Rivas",
        titulo: "Nuevos Aires",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[2],
        nombreAlbum: "Primer Vuelo",
        artistaId: idsArtistas[1],
        nombreArtista: "Mateo Rivas",
        titulo: "Sobre las nubes",
        duracionSegundos: 187,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Entre Mundos - idsAlbumes[3]
    {
        albumId: idsAlbumes[3],
        nombreAlbum: "Entre Mundos",
        artistaId: idsArtistas[1],
        nombreArtista: "Mateo Rivas",
        titulo: "Dos caminos",
        duracionSegundos: 205,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[3],
        nombreAlbum: "Entre Mundos",
        artistaId: idsArtistas[1],
        nombreArtista: "Mateo Rivas",
        titulo: "Sin fronteras",
        duracionSegundos: 220,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[3],
        nombreAlbum: "Entre Mundos",
        artistaId: idsArtistas[1],
        nombreArtista: "Mateo Rivas",
        titulo: "Volver a empezar",
        duracionSegundos: 192,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // CAMILA TORRES
    // =====================================

    // Colores del Alma - idsAlbumes[4]
    {
        albumId: idsAlbumes[4],
        nombreAlbum: "Colores del Alma",
        artistaId: idsArtistas[2],
        nombreArtista: "Camila Torres",
        titulo: "Azul profundo",
        duracionSegundos: 190,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[4],
        nombreAlbum: "Colores del Alma",
        artistaId: idsArtistas[2],
        nombreArtista: "Camila Torres",
        titulo: "Rojo pasión",
        duracionSegundos: 212,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[4],
        nombreAlbum: "Colores del Alma",
        artistaId: idsArtistas[2],
        nombreArtista: "Camila Torres",
        titulo: "Amarillo",
        duracionSegundos: 184,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Ecos del Corazón - idsAlbumes[5]
    {
        albumId: idsAlbumes[5],
        nombreAlbum: "Ecos del Corazón",
        artistaId: idsArtistas[2],
        nombreArtista: "Camila Torres",
        titulo: "Latidos",
        duracionSegundos: 201,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[5],
        nombreAlbum: "Ecos del Corazón",
        artistaId: idsArtistas[2],
        nombreArtista: "Camila Torres",
        titulo: "Recuerdos",
        duracionSegundos: 218,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[5],
        nombreAlbum: "Ecos del Corazón",
        artistaId: idsArtistas[2],
        nombreArtista: "Camila Torres",
        titulo: "Lo que queda",
        duracionSegundos: 193,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // DANIEL CRUZ
    // =====================================

    // Kilómetros - idsAlbumes[6]
    {
        albumId: idsAlbumes[6],
        nombreAlbum: "Kilómetros",
        artistaId: idsArtistas[3],
        nombreArtista: "Daniel Cruz",
        titulo: "Carretera",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[6],
        nombreAlbum: "Kilómetros",
        artistaId: idsArtistas[3],
        nombreArtista: "Daniel Cruz",
        titulo: "Motor encendido",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[6],
        nombreAlbum: "Kilómetros",
        artistaId: idsArtistas[3],
        nombreArtista: "Daniel Cruz",
        titulo: "Destino final",
        duracionSegundos: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Sin Dirección - idsAlbumes[7]
    {
        albumId: idsAlbumes[7],
        nombreAlbum: "Sin Dirección",
        artistaId: idsArtistas[3],
        nombreArtista: "Daniel Cruz",
        titulo: "Perdido",
        duracionSegundos: 205,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[7],
        nombreAlbum: "Sin Dirección",
        artistaId: idsArtistas[3],
        nombreArtista: "Daniel Cruz",
        titulo: "En la oscuridad",
        duracionSegundos: 238,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[7],
        nombreAlbum: "Sin Dirección",
        artistaId: idsArtistas[3],
        nombreArtista: "Daniel Cruz",
        titulo: "Otra oportunidad",
        duracionSegundos: 210,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // SOFÍA NAVARRO
    // =====================================

    // Pequeños Instantes - idsAlbumes[8]
    {
        albumId: idsAlbumes[8],
        nombreAlbum: "Pequeños Instantes",
        artistaId: idsArtistas[4],
        nombreArtista: "Sofía Navarro",
        titulo: "Fotografías",
        duracionSegundos: 188,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[8],
        nombreAlbum: "Pequeños Instantes",
        artistaId: idsArtistas[4],
        nombreArtista: "Sofía Navarro",
        titulo: "Un café contigo",
        duracionSegundos: 202,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[8],
        nombreAlbum: "Pequeños Instantes",
        artistaId: idsArtistas[4],
        nombreArtista: "Sofía Navarro",
        titulo: "Domingo",
        duracionSegundos: 176,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Tiempo Perdido - idsAlbumes[9]
    {
        albumId: idsAlbumes[9],
        nombreAlbum: "Tiempo Perdido",
        artistaId: idsArtistas[4],
        nombreArtista: "Sofía Navarro",
        titulo: "Reloj detenido",
        duracionSegundos: 210,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[9],
        nombreAlbum: "Tiempo Perdido",
        artistaId: idsArtistas[4],
        nombreArtista: "Sofía Navarro",
        titulo: "Ayer",
        duracionSegundos: 195,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[9],
        nombreAlbum: "Tiempo Perdido",
        artistaId: idsArtistas[4],
        nombreArtista: "Sofía Navarro",
        titulo: "El último recuerdo",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // ADRIÁN VEGA
    // =====================================

    // Circuitos - idsAlbumes[10]
    {
        albumId: idsAlbumes[10],
        nombreAlbum: "Circuitos",
        artistaId: idsArtistas[5],
        nombreArtista: "Adrián Vega",
        titulo: "Conexión",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[10],
        nombreAlbum: "Circuitos",
        artistaId: idsArtistas[5],
        nombreArtista: "Adrián Vega",
        titulo: "Máquina de sueños",
        duracionSegundos: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[10],
        nombreAlbum: "Circuitos",
        artistaId: idsArtistas[5],
        nombreArtista: "Adrián Vega",
        titulo: "Pulso digital",
        duracionSegundos: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Frecuencia - idsAlbumes[11]
    {
        albumId: idsAlbumes[11],
        nombreAlbum: "Frecuencia",
        artistaId: idsArtistas[5],
        nombreArtista: "Adrián Vega",
        titulo: "Onda expansiva",
        duracionSegundos: 218,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[11],
        nombreAlbum: "Frecuencia",
        artistaId: idsArtistas[5],
        nombreArtista: "Adrián Vega",
        titulo: "Sincronía",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[11],
        nombreAlbum: "Frecuencia",
        artistaId: idsArtistas[5],
        nombreArtista: "Adrián Vega",
        titulo: "Apagar las luces",
        duracionSegundos: 250,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // =====================================
    // LUCÍA MONTES
    // =====================================

    // Melodías de Medianoche - idsAlbumes[12]
    {
        albumId: idsAlbumes[12],
        nombreAlbum: "Melodías de Medianoche",
        artistaId: idsArtistas[6],
        nombreArtista: "Lucía Montes",
        titulo: "Piano azul",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[12],
        nombreAlbum: "Melodías de Medianoche",
        artistaId: idsArtistas[6],
        nombreArtista: "Lucía Montes",
        titulo: "Luna llena",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[12],
        nombreAlbum: "Melodías de Medianoche",
        artistaId: idsArtistas[6],
        nombreArtista: "Lucía Montes",
        titulo: "Improvisación",
        duracionSegundos: 260,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // Jazz en la Lluvia - idsAlbumes[13]
    {
        albumId: idsAlbumes[13],
        nombreAlbum: "Jazz en la Lluvia",
        artistaId: idsArtistas[6],
        nombreArtista: "Lucía Montes",
        titulo: "Gotas de lluvia",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[13],
        nombreAlbum: "Jazz en la Lluvia",
        artistaId: idsArtistas[6],
        nombreArtista: "Lucía Montes",
        titulo: "Calle vacía",
        duracionSegundos: 238,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[13],
        nombreAlbum: "Jazz en la Lluvia",
        artistaId: idsArtistas[6],
        nombreArtista: "Lucía Montes",
        titulo: "Último acorde",
        duracionSegundos: 252,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // =====================================
    // EMILIO SANTOS
    // =====================================

    // Voces del Silencio - idsAlbumes[14]
    {
        albumId: idsAlbumes[14],
        nombreAlbum: "Voces del Silencio",
        artistaId: idsArtistas[7],
        nombreArtista: "Emilio Santos",
        titulo: "Grito interior",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[14],
        nombreAlbum: "Voces del Silencio",
        artistaId: idsArtistas[7],
        nombreArtista: "Emilio Santos",
        titulo: "Sin palabras",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[14],
        nombreAlbum: "Voces del Silencio",
        artistaId: idsArtistas[7],
        nombreArtista: "Emilio Santos",
        titulo: "Despertar",
        duracionSegundos: 240,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Punto de Partida - idsAlbumes[15]
    {
        albumId: idsAlbumes[15],
        nombreAlbum: "Punto de Partida",
        artistaId: idsArtistas[7],
        nombreArtista: "Emilio Santos",
        titulo: "Volver al inicio",
        duracionSegundos: 218,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[15],
        nombreAlbum: "Punto de Partida",
        artistaId: idsArtistas[7],
        nombreArtista: "Emilio Santos",
        titulo: "Sin temor",
        duracionSegundos: 230,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[15],
        nombreAlbum: "Punto de Partida",
        artistaId: idsArtistas[7],
        nombreArtista: "Emilio Santos",
        titulo: "El camino",
        duracionSegundos: 205,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // MARIANA LEÓN
    // =====================================

    // Mariposas - idsAlbumes[16]
    {
        albumId: idsAlbumes[16],
        nombreAlbum: "Mariposas",
        artistaId: idsArtistas[8],
        nombreArtista: "Mariana León",
        titulo: "Alas de papel",
        duracionSegundos: 190,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[16],
        nombreAlbum: "Mariposas",
        artistaId: idsArtistas[8],
        nombreArtista: "Mariana León",
        titulo: "Volar contigo",
        duracionSegundos: 205,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[16],
        nombreAlbum: "Mariposas",
        artistaId: idsArtistas[8],
        nombreArtista: "Mariana León",
        titulo: "Jardín de colores",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Después del Invierno - idsAlbumes[17]
    {
        albumId: idsAlbumes[17],
        nombreAlbum: "Después del Invierno",
        artistaId: idsArtistas[8],
        nombreArtista: "Mariana León",
        titulo: "Primavera",
        duracionSegundos: 210,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[17],
        nombreAlbum: "Después del Invierno",
        artistaId: idsArtistas[8],
        nombreArtista: "Mariana León",
        titulo: "Días cálidos",
        duracionSegundos: 195,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[17],
        nombreAlbum: "Después del Invierno",
        artistaId: idsArtistas[8],
        nombreArtista: "Mariana León",
        titulo: "Renacer",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // NICOLÁS FUENTES
    // =====================================

    // Mapas - idsAlbumes[18]
    {
        albumId: idsAlbumes[18],
        nombreAlbum: "Mapas",
        artistaId: idsArtistas[9],
        nombreArtista: "Nicolás Fuentes",
        titulo: "Punto cardinal",
        duracionSegundos: 200,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[18],
        nombreAlbum: "Mapas",
        artistaId: idsArtistas[9],
        nombreArtista: "Nicolás Fuentes",
        titulo: "Caminos cruzados",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[18],
        nombreAlbum: "Mapas",
        artistaId: idsArtistas[9],
        nombreArtista: "Nicolás Fuentes",
        titulo: "Norte",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Lugares Lejanos - idsAlbumes[19]
    {
        albumId: idsAlbumes[19],
        nombreAlbum: "Lugares Lejanos",
        artistaId: idsArtistas[9],
        nombreArtista: "Nicolás Fuentes",
        titulo: "La distancia",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[19],
        nombreAlbum: "Lugares Lejanos",
        artistaId: idsArtistas[9],
        nombreArtista: "Nicolás Fuentes",
        titulo: "Horizonte",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[19],
        nombreAlbum: "Lugares Lejanos",
        artistaId: idsArtistas[9],
        nombreArtista: "Nicolás Fuentes",
        titulo: "Regreso a casa",
        duracionSegundos: 235,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // ISABELLA REYES
    // =====================================

    // Espejos - idsAlbumes[20]
    {
        albumId: idsAlbumes[20],
        nombreAlbum: "Espejos",
        artistaId: idsArtistas[10],
        nombreArtista: "Isabella Reyes",
        titulo: "Reflejo",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "RB"
    },
    {
        albumId: idsAlbumes[20],
        nombreAlbum: "Espejos",
        artistaId: idsArtistas[10],
        nombreArtista: "Isabella Reyes",
        titulo: "Otra versión",
        duracionSegundos: 220,
        numeroPista: 2,
        generoMusical: "RB"
    },
    {
        albumId: idsAlbumes[20],
        nombreAlbum: "Espejos",
        artistaId: idsArtistas[10],
        nombreArtista: "Isabella Reyes",
        titulo: "Miradas",
        duracionSegundos: 205,
        numeroPista: 3,
        generoMusical: "RB"
    },

    // Luz Interior - idsAlbumes[21]
    {
        albumId: idsAlbumes[21],
        nombreAlbum: "Luz Interior",
        artistaId: idsArtistas[10],
        nombreArtista: "Isabella Reyes",
        titulo: "Brillo propio",
        duracionSegundos: 210,
        numeroPista: 1,
        generoMusical: "RB"
    },
    {
        albumId: idsAlbumes[21],
        nombreAlbum: "Luz Interior",
        artistaId: idsArtistas[10],
        nombreArtista: "Isabella Reyes",
        titulo: "Sin miedo a amar",
        duracionSegundos: 225,
        numeroPista: 2,
        generoMusical: "RB"
    },
    {
        albumId: idsAlbumes[21],
        nombreAlbum: "Luz Interior",
        artistaId: idsArtistas[10],
        nombreArtista: "Isabella Reyes",
        titulo: "Mi verdad",
        duracionSegundos: 190,
        numeroPista: 3,
        generoMusical: "RB"
    },

    // =====================================
    // GABRIEL MOLINA
    // =====================================

    // Blue Nights - idsAlbumes[22]
    {
        albumId: idsAlbumes[22],
        nombreAlbum: "Blue Nights",
        artistaId: idsArtistas[11],
        nombreArtista: "Gabriel Molina",
        titulo: "Midnight Walk",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[22],
        nombreAlbum: "Blue Nights",
        artistaId: idsArtistas[11],
        nombreArtista: "Gabriel Molina",
        titulo: "Blue Moon",
        duracionSegundos: 255,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[22],
        nombreAlbum: "Blue Nights",
        artistaId: idsArtistas[11],
        nombreArtista: "Gabriel Molina",
        titulo: "Last Drink",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // Café y Jazz - idsAlbumes[23]
    {
        albumId: idsAlbumes[23],
        nombreAlbum: "Café y Jazz",
        artistaId: idsArtistas[11],
        nombreArtista: "Gabriel Molina",
        titulo: "Una taza más",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[23],
        nombreAlbum: "Café y Jazz",
        artistaId: idsArtistas[11],
        nombreArtista: "Gabriel Molina",
        titulo: "Conversaciones",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[23],
        nombreAlbum: "Café y Jazz",
        artistaId: idsArtistas[11],
        nombreArtista: "Gabriel Molina",
        titulo: "A media noche",
        duracionSegundos: 250,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // =====================================
    // RENATA CASTILLO
    // =====================================

    // Sin Miedo - idsAlbumes[24]
    {
        albumId: idsAlbumes[24],
        nombreAlbum: "Sin Miedo",
        artistaId: idsArtistas[12],
        nombreArtista: "Renata Castillo",
        titulo: "Libre",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[24],
        nombreAlbum: "Sin Miedo",
        artistaId: idsArtistas[12],
        nombreArtista: "Renata Castillo",
        titulo: "Sin cadenas",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[24],
        nombreAlbum: "Sin Miedo",
        artistaId: idsArtistas[12],
        nombreArtista: "Renata Castillo",
        titulo: "Valiente",
        duracionSegundos: 200,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Nuevos Comienzos - idsAlbumes[25]
    {
        albumId: idsAlbumes[25],
        nombreAlbum: "Nuevos Comienzos",
        artistaId: idsArtistas[12],
        nombreArtista: "Renata Castillo",
        titulo: "Hoy comienza",
        duracionSegundos: 210,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[25],
        nombreAlbum: "Nuevos Comienzos",
        artistaId: idsArtistas[12],
        nombreArtista: "Renata Castillo",
        titulo: "Un nuevo sol",
        duracionSegundos: 190,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[25],
        nombreAlbum: "Nuevos Comienzos",
        artistaId: idsArtistas[12],
        nombreArtista: "Renata Castillo",
        titulo: "Sin mirar atrás",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // SEBASTIÁN LUNA
    // =====================================

    // Cenizas - idsAlbumes[26]
    {
        albumId: idsAlbumes[26],
        nombreAlbum: "Cenizas",
        artistaId: idsArtistas[13],
        nombreArtista: "Sebastián Luna",
        titulo: "Lo que quedó",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[26],
        nombreAlbum: "Cenizas",
        artistaId: idsArtistas[13],
        nombreArtista: "Sebastián Luna",
        titulo: "Fuego apagado",
        duracionSegundos: 240,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[26],
        nombreAlbum: "Cenizas",
        artistaId: idsArtistas[13],
        nombreArtista: "Sebastián Luna",
        titulo: "Renacer del polvo",
        duracionSegundos: 215,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Tormenta - idsAlbumes[27]
    {
        albumId: idsAlbumes[27],
        nombreAlbum: "Tormenta",
        artistaId: idsArtistas[13],
        nombreArtista: "Sebastián Luna",
        titulo: "Truenos",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[27],
        nombreAlbum: "Tormenta",
        artistaId: idsArtistas[13],
        nombreArtista: "Sebastián Luna",
        titulo: "Lluvia de fuego",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[27],
        nombreAlbum: "Tormenta",
        artistaId: idsArtistas[13],
        nombreArtista: "Sebastián Luna",
        titulo: "Después del caos",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // ELENA VARGAS
    // =====================================

    // Flores de Invierno - idsAlbumes[28]
    {
        albumId: idsAlbumes[28],
        nombreAlbum: "Flores de Invierno",
        artistaId: idsArtistas[14],
        nombreArtista: "Elena Vargas",
        titulo: "Nieve y pétalos",
        duracionSegundos: 190,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[28],
        nombreAlbum: "Flores de Invierno",
        artistaId: idsArtistas[14],
        nombreArtista: "Elena Vargas",
        titulo: "Frío en abril",
        duracionSegundos: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[28],
        nombreAlbum: "Flores de Invierno",
        artistaId: idsArtistas[14],
        nombreArtista: "Elena Vargas",
        titulo: "Flor de hielo",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // El Otro Lado - idsAlbumes[29]
    {
        albumId: idsAlbumes[29],
        nombreAlbum: "El Otro Lado",
        artistaId: idsArtistas[14],
        nombreArtista: "Elena Vargas",
        titulo: "Puerta abierta",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[29],
        nombreAlbum: "El Otro Lado",
        artistaId: idsArtistas[14],
        nombreArtista: "Elena Vargas",
        titulo: "Más allá",
        duracionSegundos: 200,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[29],
        nombreAlbum: "El Otro Lado",
        artistaId: idsArtistas[14],
        nombreArtista: "Elena Vargas",
        titulo: "Nuevo amanecer",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // LOS ECOS DEL NORTE
    // =====================================

    // Luces de Medianoche - idsAlbumes[30]
    {
        albumId: idsAlbumes[30],
        nombreAlbum: "Luces de Medianoche",
        artistaId: idsArtistas[15],
        nombreArtista: "Los Ecos del Norte",
        titulo: "Ecos en la ciudad",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[30],
        nombreAlbum: "Luces de Medianoche",
        artistaId: idsArtistas[15],
        nombreArtista: "Los Ecos del Norte",
        titulo: "Asfalto",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[30],
        nombreAlbum: "Luces de Medianoche",
        artistaId: idsArtistas[15],
        nombreArtista: "Los Ecos del Norte",
        titulo: "Último tren",
        duracionSegundos: 252,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Fuego y Niebla - idsAlbumes[31]
    {
        albumId: idsAlbumes[31],
        nombreAlbum: "Fuego y Niebla",
        artistaId: idsArtistas[15],
        nombreArtista: "Los Ecos del Norte",
        titulo: "Chispa",
        duracionSegundos: 201,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[31],
        nombreAlbum: "Fuego y Niebla",
        artistaId: idsArtistas[15],
        nombreArtista: "Los Ecos del Norte",
        titulo: "Neblina",
        duracionSegundos: 228,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[31],
        nombreAlbum: "Fuego y Niebla",
        artistaId: idsArtistas[15],
        nombreArtista: "Los Ecos del Norte",
        titulo: "Horizonte rojo",
        duracionSegundos: 235,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // =====================================
    // HORIZONTE AZUL
    // =====================================

    // Cielos Lejanos - idsAlbumes[32]
    {
        albumId: idsAlbumes[32],
        nombreAlbum: "Cielos Lejanos",
        artistaId: idsArtistas[16],
        nombreArtista: "Horizonte Azul",
        titulo: "Nubes viajeras",
        duracionSegundos: 200,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[32],
        nombreAlbum: "Cielos Lejanos",
        artistaId: idsArtistas[16],
        nombreArtista: "Horizonte Azul",
        titulo: "Cielo abierto",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[32],
        nombreAlbum: "Cielos Lejanos",
        artistaId: idsArtistas[16],
        nombreArtista: "Horizonte Azul",
        titulo: "Viento del sur",
        duracionSegundos: 190,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Horizonte Infinito - idsAlbumes[33]
    {
        albumId: idsAlbumes[33],
        nombreAlbum: "Horizonte Infinito",
        artistaId: idsArtistas[16],
        nombreArtista: "Horizonte Azul",
        titulo: "Más lejos",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[33],
        nombreAlbum: "Horizonte Infinito",
        artistaId: idsArtistas[16],
        nombreArtista: "Horizonte Azul",
        titulo: "Sin final",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[33],
        nombreAlbum: "Horizonte Infinito",
        artistaId: idsArtistas[16],
        nombreArtista: "Horizonte Azul",
        titulo: "El último cielo",
        duracionSegundos: 230,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // VÉRTIGO
    // =====================================

    // Caída Libre - idsAlbumes[34]
    {
        albumId: idsAlbumes[34],
        nombreAlbum: "Caída Libre",
        artistaId: idsArtistas[17],
        nombreArtista: "Vértigo",
        titulo: "Sin gravedad",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[34],
        nombreAlbum: "Caída Libre",
        artistaId: idsArtistas[17],
        nombreArtista: "Vértigo",
        titulo: "Al borde",
        duracionSegundos: 240,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[34],
        nombreAlbum: "Caída Libre",
        artistaId: idsArtistas[17],
        nombreArtista: "Vértigo",
        titulo: "Descontrol",
        duracionSegundos: 215,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Gravedad - idsAlbumes[35]
    {
        albumId: idsAlbumes[35],
        nombreAlbum: "Gravedad",
        artistaId: idsArtistas[17],
        nombreArtista: "Vértigo",
        titulo: "Atracción",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[35],
        nombreAlbum: "Gravedad",
        artistaId: idsArtistas[17],
        nombreArtista: "Vértigo",
        titulo: "Órbita",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[35],
        nombreAlbum: "Gravedad",
        artistaId: idsArtistas[17],
        nombreArtista: "Vértigo",
        titulo: "Caer contigo",
        duracionSegundos: 210,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // LUNA ELÉCTRICA
    // =====================================

    // Electricidad - idsAlbumes[36]
    {
        albumId: idsAlbumes[36],
        nombreAlbum: "Electricidad",
        artistaId: idsArtistas[18],
        nombreArtista: "Luna Eléctrica",
        titulo: "Descarga",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[36],
        nombreAlbum: "Electricidad",
        artistaId: idsArtistas[18],
        nombreArtista: "Luna Eléctrica",
        titulo: "Voltaje",
        duracionSegundos: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[36],
        nombreAlbum: "Electricidad",
        artistaId: idsArtistas[18],
        nombreArtista: "Luna Eléctrica",
        titulo: "Energía nocturna",
        duracionSegundos: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Desconexión - idsAlbumes[37]
    {
        albumId: idsAlbumes[37],
        nombreAlbum: "Desconexión",
        artistaId: idsArtistas[18],
        nombreArtista: "Luna Eléctrica",
        titulo: "Modo avión",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[37],
        nombreAlbum: "Desconexión",
        artistaId: idsArtistas[18],
        nombreArtista: "Luna Eléctrica",
        titulo: "Silencio digital",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[37],
        nombreAlbum: "Desconexión",
        artistaId: idsArtistas[18],
        nombreArtista: "Luna Eléctrica",
        titulo: "Reiniciar",
        duracionSegundos: 250,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // =====================================
    // LOS VIAJEROS
    // =====================================

    // Rutas Perdidas - idsAlbumes[38]
    {
        albumId: idsAlbumes[38],
        nombreAlbum: "Rutas Perdidas",
        artistaId: idsArtistas[19],
        nombreArtista: "Los Viajeros",
        titulo: "Maletas listas",
        duracionSegundos: 200,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[38],
        nombreAlbum: "Rutas Perdidas",
        artistaId: idsArtistas[19],
        nombreArtista: "Los Viajeros",
        titulo: "Estación central",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[38],
        nombreAlbum: "Rutas Perdidas",
        artistaId: idsArtistas[19],
        nombreArtista: "Los Viajeros",
        titulo: "Vagón vacío",
        duracionSegundos: 190,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Kilómetro Final - idsAlbumes[39]
    {
        albumId: idsAlbumes[39],
        nombreAlbum: "Kilómetro Final",
        artistaId: idsArtistas[19],
        nombreArtista: "Los Viajeros",
        titulo: "Última parada",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[39],
        nombreAlbum: "Kilómetro Final",
        artistaId: idsArtistas[19],
        nombreArtista: "Los Viajeros",
        titulo: "Carreteras nuevas",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[39],
        nombreAlbum: "Kilómetro Final",
        artistaId: idsArtistas[19],
        nombreArtista: "Los Viajeros",
        titulo: "Llegar a casa",
        duracionSegundos: 230,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // RITMO SALVAJE
    // =====================================

    // Instinto - idsAlbumes[40]
    {
        albumId: idsAlbumes[40],
        nombreAlbum: "Instinto",
        artistaId: idsArtistas[20],
        nombreArtista: "Ritmo Salvaje",
        titulo: "Sin control",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[40],
        nombreAlbum: "Instinto",
        artistaId: idsArtistas[20],
        nombreArtista: "Ritmo Salvaje",
        titulo: "Animal",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[40],
        nombreAlbum: "Instinto",
        artistaId: idsArtistas[20],
        nombreArtista: "Ritmo Salvaje",
        titulo: "Piel de acero",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Furia - idsAlbumes[41]
    {
        albumId: idsAlbumes[41],
        nombreAlbum: "Furia",
        artistaId: idsArtistas[20],
        nombreArtista: "Ritmo Salvaje",
        titulo: "Explosión",
        duracionSegundos: 235,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[41],
        nombreAlbum: "Furia",
        artistaId: idsArtistas[20],
        nombreArtista: "Ritmo Salvaje",
        titulo: "Romper las reglas",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[41],
        nombreAlbum: "Furia",
        artistaId: idsArtistas[20],
        nombreArtista: "Ritmo Salvaje",
        titulo: "Último golpe",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // NIEBLA ROJA
    // =====================================

    // Sombras - idsAlbumes[42]
    {
        albumId: idsAlbumes[42],
        nombreAlbum: "Sombras",
        artistaId: idsArtistas[21],
        nombreArtista: "Niebla Roja",
        titulo: "En la penumbra",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[42],
        nombreAlbum: "Sombras",
        artistaId: idsArtistas[21],
        nombreArtista: "Niebla Roja",
        titulo: "Espectros",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[42],
        nombreAlbum: "Sombras",
        artistaId: idsArtistas[21],
        nombreArtista: "Niebla Roja",
        titulo: "Noche eterna",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Rojo Carmesí - idsAlbumes[43]
    {
        albumId: idsAlbumes[43],
        nombreAlbum: "Rojo Carmesí",
        artistaId: idsArtistas[21],
        nombreArtista: "Niebla Roja",
        titulo: "Sangre y fuego",
        duracionSegundos: 235,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[43],
        nombreAlbum: "Rojo Carmesí",
        artistaId: idsArtistas[21],
        nombreArtista: "Niebla Roja",
        titulo: "Llamas",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[43],
        nombreAlbum: "Rojo Carmesí",
        artistaId: idsArtistas[21],
        nombreArtista: "Niebla Roja",
        titulo: "Después del fuego",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // =====================================
    // MAR ABIERTO
    // =====================================

    // Mareas - idsAlbumes[44]
    {
        albumId: idsAlbumes[44],
        nombreAlbum: "Mareas",
        artistaId: idsArtistas[22],
        nombreArtista: "Mar Abierto",
        titulo: "Agua salada",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[44],
        nombreAlbum: "Mareas",
        artistaId: idsArtistas[22],
        nombreArtista: "Mar Abierto",
        titulo: "Arena",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[44],
        nombreAlbum: "Mareas",
        artistaId: idsArtistas[22],
        nombreArtista: "Mar Abierto",
        titulo: "Olas tranquilas",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Océanos - idsAlbumes[45]
    {
        albumId: idsAlbumes[45],
        nombreAlbum: "Océanos",
        artistaId: idsArtistas[22],
        nombreArtista: "Mar Abierto",
        titulo: "Mar profundo",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[45],
        nombreAlbum: "Océanos",
        artistaId: idsArtistas[22],
        nombreArtista: "Mar Abierto",
        titulo: "Navegantes",
        duracionSegundos: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[45],
        nombreAlbum: "Océanos",
        artistaId: idsArtistas[22],
        nombreArtista: "Mar Abierto",
        titulo: "La última ola",
        duracionSegundos: 230,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // NEÓN
    // =====================================

    // Luz Artificial - idsAlbumes[46]
    {
        albumId: idsAlbumes[46],
        nombreAlbum: "Luz Artificial",
        artistaId: idsArtistas[23],
        nombreArtista: "Neón",
        titulo: "Ciudad brillante",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[46],
        nombreAlbum: "Luz Artificial",
        artistaId: idsArtistas[23],
        nombreArtista: "Neón",
        titulo: "Luces de neón",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[46],
        nombreAlbum: "Luz Artificial",
        artistaId: idsArtistas[23],
        nombreArtista: "Neón",
        titulo: "Noche sintética",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Pulsaciones - idsAlbumes[47]
    {
        albumId: idsAlbumes[47],
        nombreAlbum: "Pulsaciones",
        artistaId: idsArtistas[23],
        nombreArtista: "Neón",
        titulo: "Latido eléctrico",
        duracionSegundos: 235,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[47],
        nombreAlbum: "Pulsaciones",
        artistaId: idsArtistas[23],
        nombreArtista: "Neón",
        titulo: "Ritmo artificial",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[47],
        nombreAlbum: "Pulsaciones",
        artistaId: idsArtistas[23],
        nombreArtista: "Neón",
        titulo: "Bajo la luz",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // =====================================
    // LOS ERRANTES
    // =====================================

    // Tierra Extraña - idsAlbumes[48]
    {
        albumId: idsAlbumes[48],
        nombreAlbum: "Tierra Extraña",
        artistaId: idsArtistas[24],
        nombreArtista: "Los Errantes",
        titulo: "Pueblo fantasma",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[48],
        nombreAlbum: "Tierra Extraña",
        artistaId: idsArtistas[24],
        nombreArtista: "Los Errantes",
        titulo: "Caminante",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[48],
        nombreAlbum: "Tierra Extraña",
        artistaId: idsArtistas[24],
        nombreArtista: "Los Errantes",
        titulo: "Sin hogar",
        duracionSegundos: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Caminos - idsAlbumes[49]
    {
        albumId: idsAlbumes[49],
        nombreAlbum: "Caminos",
        artistaId: idsArtistas[24],
        nombreArtista: "Los Errantes",
        titulo: "Cruce de caminos",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[49],
        nombreAlbum: "Caminos",
        artistaId: idsArtistas[24],
        nombreArtista: "Los Errantes",
        titulo: "Polvo en los zapatos",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[49],
        nombreAlbum: "Caminos",
        artistaId: idsArtistas[24],
        nombreArtista: "Los Errantes",
        titulo: "Sin destino",
        duracionSegundos: 210,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // PRISMA
    // =====================================

    // Fragmentos - idsAlbumes[50]
    {
        albumId: idsAlbumes[50],
        nombreAlbum: "Fragmentos",
        artistaId: idsArtistas[25],
        nombreArtista: "Prisma",
        titulo: "Piezas de cristal",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[50],
        nombreAlbum: "Fragmentos",
        artistaId: idsArtistas[25],
        nombreArtista: "Prisma",
        titulo: "Rompecabezas",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[50],
        nombreAlbum: "Fragmentos",
        artistaId: idsArtistas[25],
        nombreArtista: "Prisma",
        titulo: "Mil colores",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Transparencia - idsAlbumes[51]
    {
        albumId: idsAlbumes[51],
        nombreAlbum: "Transparencia",
        artistaId: idsArtistas[25],
        nombreArtista: "Prisma",
        titulo: "Cristal",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[51],
        nombreAlbum: "Transparencia",
        artistaId: idsArtistas[25],
        nombreArtista: "Prisma",
        titulo: "A través de ti",
        duracionSegundos: 200,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[51],
        nombreAlbum: "Transparencia",
        artistaId: idsArtistas[25],
        nombreArtista: "Prisma",
        titulo: "Reflejos de luz",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // FRECUENCIA CERO
    // =====================================

    // Ruido Blanco - idsAlbumes[52]
    {
        albumId: idsAlbumes[52],
        nombreAlbum: "Ruido Blanco",
        artistaId: idsArtistas[26],
        nombreArtista: "Frecuencia Cero",
        titulo: "Interferencia",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[52],
        nombreAlbum: "Ruido Blanco",
        artistaId: idsArtistas[26],
        nombreArtista: "Frecuencia Cero",
        titulo: "Estática",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[52],
        nombreAlbum: "Ruido Blanco",
        artistaId: idsArtistas[26],
        nombreArtista: "Frecuencia Cero",
        titulo: "Sin señal",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Señales - idsAlbumes[53]
    {
        albumId: idsAlbumes[53],
        nombreAlbum: "Señales",
        artistaId: idsArtistas[26],
        nombreArtista: "Frecuencia Cero",
        titulo: "Código perdido",
        duracionSegundos: 235,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[53],
        nombreAlbum: "Señales",
        artistaId: idsArtistas[26],
        nombreArtista: "Frecuencia Cero",
        titulo: "Mensaje oculto",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[53],
        nombreAlbum: "Señales",
        artistaId: idsArtistas[26],
        nombreArtista: "Frecuencia Cero",
        titulo: "Frecuencia perdida",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // =====================================
    // JARDÍN LUNAR
    // =====================================

    // Jardines Secretos - idsAlbumes[54]
    {
        albumId: idsAlbumes[54],
        nombreAlbum: "Jardines Secretos",
        artistaId: idsArtistas[27],
        nombreArtista: "Jardín Lunar",
        titulo: "Entre las flores",
        duracionSegundos: 190,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[54],
        nombreAlbum: "Jardines Secretos",
        artistaId: idsArtistas[27],
        nombreArtista: "Jardín Lunar",
        titulo: "Mariposas nocturnas",
        duracionSegundos: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[54],
        nombreAlbum: "Jardines Secretos",
        artistaId: idsArtistas[27],
        nombreArtista: "Jardín Lunar",
        titulo: "Raíces",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Luz de Luna - idsAlbumes[55]
    {
        albumId: idsAlbumes[55],
        nombreAlbum: "Luz de Luna",
        artistaId: idsArtistas[27],
        nombreArtista: "Jardín Lunar",
        titulo: "Noche plateada",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[55],
        nombreAlbum: "Luz de Luna",
        artistaId: idsArtistas[27],
        nombreArtista: "Jardín Lunar",
        titulo: "Sueños de jardín",
        duracionSegundos: 200,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[55],
        nombreAlbum: "Luz de Luna",
        artistaId: idsArtistas[27],
        nombreArtista: "Jardín Lunar",
        titulo: "Bajo las estrellas",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // CÓDIGO SONORO
    // =====================================

    // Ondas - idsAlbumes[56]
    {
        albumId: idsAlbumes[56],
        nombreAlbum: "Ondas",
        artistaId: idsArtistas[28],
        nombreArtista: "Código Sonoro",
        titulo: "Señal de entrada",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[56],
        nombreAlbum: "Ondas",
        artistaId: idsArtistas[28],
        nombreArtista: "Código Sonoro",
        titulo: "Vibración",
        duracionSegundos: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[56],
        nombreAlbum: "Ondas",
        artistaId: idsArtistas[28],
        nombreArtista: "Código Sonoro",
        titulo: "Eco digital",
        duracionSegundos: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Resonancia - idsAlbumes[57]
    {
        albumId: idsAlbumes[57],
        nombreAlbum: "Resonancia",
        artistaId: idsArtistas[28],
        nombreArtista: "Código Sonoro",
        titulo: "Reverberación",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[57],
        nombreAlbum: "Resonancia",
        artistaId: idsArtistas[28],
        nombreArtista: "Código Sonoro",
        titulo: "Onda sonora",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[57],
        nombreAlbum: "Resonancia",
        artistaId: idsArtistas[28],
        nombreArtista: "Código Sonoro",
        titulo: "Última frecuencia",
        duracionSegundos: 250,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // =====================================
    // LOS ÚLTIMOS DÍAS
    // =====================================

    // El Último Verano - idsAlbumes[58]
    {
        albumId: idsAlbumes[58],
        nombreAlbum: "El Último Verano",
        artistaId: idsArtistas[29],
        nombreArtista: "Los Últimos Días",
        titulo: "Sol de agosto",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[58],
        nombreAlbum: "El Último Verano",
        artistaId: idsArtistas[29],
        nombreArtista: "Los Últimos Días",
        titulo: "Arena caliente",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[58],
        nombreAlbum: "El Último Verano",
        artistaId: idsArtistas[29],
        nombreArtista: "Los Últimos Días",
        titulo: "Adiós al verano",
        duracionSegundos: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Días Grises - idsAlbumes[59]
    {
        albumId: idsAlbumes[59],
        nombreAlbum: "Días Grises",
        artistaId: idsArtistas[29],
        nombreArtista: "Los Últimos Días",
        titulo: "Cielo nublado",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[59],
        nombreAlbum: "Días Grises",
        artistaId: idsArtistas[29],
        nombreArtista: "Los Últimos Días",
        titulo: "Última llamada",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[59],
        nombreAlbum: "Días Grises",
        artistaId: idsArtistas[29],
        nombreArtista: "Los Últimos Días",
        titulo: "Cuando todo termine",
        duracionSegundos: 250,
        numeroPista: 3,
        generoMusical: "ROCK"
    }

]);
