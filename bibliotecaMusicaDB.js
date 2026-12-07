// Reinicia las colecciones para evitar duplicados al volver a ejecutar el script
db.artistas.drop();
db.albumes.drop();
db.canciones.drop();

const resArtistas = db.artistas.insertMany([

    // =====================================
    // ARTISTAS SOLISTAS (15)
    // =====================================

    {
        nombre: "Valeria Solís",
        imagenURL: "/imagenes/artistas/valeria.jpg",
        generoMusical: "INDIE",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Mateo Rivas",
        imagenURL: "/imagenes/artistas/mateo.jpg",
        generoMusical: "POP",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Camila Torres",
        imagenURL: "/imagenes/artistas/camila.jpg",
        generoMusical: "POP",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Daniel Cruz",
        imagenURL: "/imagenes/artistas/daniel.jpg",
        generoMusical: "ROCK",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Sofía Navarro",
        imagenURL: "/imagenes/artistas/sofia.jpg",
        generoMusical: "INDIE",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Adrián Vega",
        imagenURL: "/imagenes/artistas/adrian.jpg",
        generoMusical: "ELECTRONICA",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Lucía Montes",
        imagenURL: "/imagenes/artistas/lucia.jpg",
        generoMusical: "JAZZ",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Emilio Santos",
        imagenURL: "/imagenes/artistas/emilio.jpg",
        generoMusical: "ROCK",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Mariana León",
        imagenURL: "/imagenes/artistas/mariana.jpg",
        generoMusical: "POP",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Nicolás Fuentes",
        imagenURL: "/imagenes/artistas/nicolas.jpg",
        generoMusical: "INDIE",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Isabella Reyes",
        imagenURL: "/imagenes/artistas/isabella.jpg",
        generoMusical: "RB",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Gabriel Molina",
        imagenURL: "/imagenes/artistas/gabriel.jpg",
        generoMusical: "JAZZ",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Renata Castillo",
        imagenURL: "/imagenes/artistas/renata.jpg",
        generoMusical: "POP",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Sebastián Luna",
        imagenURL: "/imagenes/artistas/sebastian.jpg",
        generoMusical: "ROCK",
        tipo: "SOLISTA",
        integrantes: []
    },
    {
        nombre: "Elena Vargas",
        imagenURL: "/imagenes/artistas/elena.jpg",
        generoMusical: "INDIE",
        tipo: "SOLISTA",
        integrantes: []
    },

    // =====================================
    // ARTISTAS DE BANDAS (15)
    // =====================================

    {
        nombre: "Los Ecos del Norte",
        imagenURL: "/imagenes/artistas/los_ecos.jpg",
        generoMusical: "ROCK_ALTERNATIVO",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Carlos Mendoza",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-03-15"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/horizonte.jpg",
        generoMusical: "INDIE",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Andrés Ramírez",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-05-12"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/vertigo.jpg",
        generoMusical: "ROCK",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Diego Flores",
                rol: "Vocalista",
                fechaIngreso: new Date("2018-06-20"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/luna.jpg",
        generoMusical: "ELECTRONICA",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Fernando Ortiz",
                rol: "Teclado",
                fechaIngreso: new Date("2020-01-15"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/viajeros.jpg",
        generoMusical: "POP",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Ricardo Medina",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-07-10"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/ritmo.jpg",
        generoMusical: "ROCK",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Javier Romero",
                rol: "Bajo",
                fechaIngreso: new Date("2018-09-12"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/niebla.jpg",
        generoMusical: "ROCK_ALTERNATIVO",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Manuel Navarro",
                rol: "Guitarra",
                fechaIngreso: new Date("2019-02-14"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/mar.jpg",
        generoMusical: "INDIE",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Santiago Vega",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-08-20"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/neon.jpg",
        generoMusical: "ELECTRONICA",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Alejandro Reyes",
                rol: "Teclado",
                fechaIngreso: new Date("2020-05-10"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/errantes.jpg",
        generoMusical: "ROCK",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Roberto Luna",
                rol: "Vocalista",
                fechaIngreso: new Date("2018-04-12"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/prisma.jpg",
        generoMusical: "POP",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Eduardo Molina",
                rol: "Guitarra",
                fechaIngreso: new Date("2020-02-10"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/frecuencia.jpg",
        generoMusical: "ROCK_ALTERNATIVO",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Pablo León",
                rol: "Vocalista",
                fechaIngreso: new Date("2019-04-12"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/jardin.jpg",
        generoMusical: "INDIE",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Arturo Rivas",
                rol: "Batería",
                fechaIngreso: new Date("2019-02-20"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/codigo.jpg",
        generoMusical: "ELECTRONICA",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Tomás Aguilar",
                rol: "Bajo",
                fechaIngreso: new Date("2019-06-10"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        imagenURL: "/imagenes/artistas/ultimos.jpg",
        generoMusical: "ROCK",
        tipo: "BANDA",
        integrantes: [
            {
                _id: new ObjectId(),
                nombreCompleto: "Iván Salazar",
                rol: "Vocalista",
                fechaIngreso: new Date("2018-11-10"),
                fechaSalida: null,
                activo: true
            },
            {
                _id: new ObjectId(),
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
        idArtista: idsArtistas[0],
        nombre: "Días de Sol",
        fechaLanzamiento: new Date("2022-04-12"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/dias_de_sol.jpg"
    },
    {
        idArtista: idsArtistas[0],
        nombre: "Noches de Abril",
        fechaLanzamiento: new Date("2024-02-20"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/noches_de_abril.jpg"
    },

    // MATEO RIVAS
    {
        idArtista: idsArtistas[1],
        nombre: "Primer Vuelo",
        fechaLanzamiento: new Date("2021-03-15"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/primer_vuelo.jpg"
    },
    {
        idArtista: idsArtistas[1],
        nombre: "Entre Mundos",
        fechaLanzamiento: new Date("2023-07-20"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/entre_mundos.jpg"
    },

    // CAMILA TORRES
    {
        idArtista: idsArtistas[2],
        nombre: "Colores del Alma",
        fechaLanzamiento: new Date("2020-05-10"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/colores_del_alma.jpg"
    },
    {
        idArtista: idsArtistas[2],
        nombre: "Ecos del Corazón",
        fechaLanzamiento: new Date("2023-09-18"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/ecos_del_corazon.jpg"
    },

    // DANIEL CRUZ
    {
        idArtista: idsArtistas[3],
        nombre: "Kilómetros",
        fechaLanzamiento: new Date("2021-02-14"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/kilometros.jpg"
    },
    {
        idArtista: idsArtistas[3],
        nombre: "Sin Dirección",
        fechaLanzamiento: new Date("2024-06-12"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/sin_direccion.jpg"
    },

    // SOFÍA NAVARRO
    {
        idArtista: idsArtistas[4],
        nombre: "Pequeños Instantes",
        fechaLanzamiento: new Date("2022-01-20"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/pequenos_instantes.jpg"
    },
    {
        idArtista: idsArtistas[4],
        nombre: "Tiempo Perdido",
        fechaLanzamiento: new Date("2024-04-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/tiempo_perdido.jpg"
    },

    // ADRIÁN VEGA
    {
        idArtista: idsArtistas[5],
        nombre: "Circuitos",
        fechaLanzamiento: new Date("2021-08-15"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/circuitos.jpg"
    },
    {
        idArtista: idsArtistas[5],
        nombre: "Frecuencia",
        fechaLanzamiento: new Date("2023-11-12"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/frecuencia.jpg"
    },

    // LUCÍA MONTES
    {
        idArtista: idsArtistas[6],
        nombre: "Melodías de Medianoche",
        fechaLanzamiento: new Date("2020-10-10"),
        generoMusical: "JAZZ",
        imagenPortadaURL: "/imagenes/albumes/melodias_medianoche.jpg"
    },
    {
        idArtista: idsArtistas[6],
        nombre: "Jazz en la Lluvia",
        fechaLanzamiento: new Date("2023-05-20"),
        generoMusical: "JAZZ",
        imagenPortadaURL: "/imagenes/albumes/jazz_lluvia.jpg"
    },

    // EMILIO SANTOS
    {
        idArtista: idsArtistas[7],
        nombre: "Voces del Silencio",
        fechaLanzamiento: new Date("2021-04-15"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/voces_silencio.jpg"
    },
    {
        idArtista: idsArtistas[7],
        nombre: "Punto de Partida",
        fechaLanzamiento: new Date("2024-08-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/punto_partida.jpg"
    },

    // MARIANA LEÓN
    {
        idArtista: idsArtistas[8],
        nombre: "Mariposas",
        fechaLanzamiento: new Date("2020-06-12"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/mariposas.jpg"
    },
    {
        idArtista: idsArtistas[8],
        nombre: "Después del Invierno",
        fechaLanzamiento: new Date("2023-10-15"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/despues_invierno.jpg"
    },

    // NICOLÁS FUENTES
    {
        idArtista: idsArtistas[9],
        nombre: "Mapas",
        fechaLanzamiento: new Date("2021-07-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/mapas.jpg"
    },
    {
        idArtista: idsArtistas[9],
        nombre: "Lugares Lejanos",
        fechaLanzamiento: new Date("2024-01-20"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/lugares_lejanos.jpg"
    },

    // ISABELLA REYES
    {
        idArtista: idsArtistas[10],
        nombre: "Espejos",
        fechaLanzamiento: new Date("2020-09-12"),
        generoMusical: "RB",
        imagenPortadaURL: "/imagenes/albumes/espejos.jpg"
    },
    {
        idArtista: idsArtistas[10],
        nombre: "Luz Interior",
        fechaLanzamiento: new Date("2023-12-10"),
        generoMusical: "RB",
        imagenPortadaURL: "/imagenes/albumes/luz_interior.jpg"
    },

    // GABRIEL MOLINA
    {
        idArtista: idsArtistas[11],
        nombre: "Blue Nights",
        fechaLanzamiento: new Date("2021-05-15"),
        generoMusical: "JAZZ",
        imagenPortadaURL: "/imagenes/albumes/blue_nights.jpg"
    },
    {
        idArtista: idsArtistas[11],
        nombre: "Café y Jazz",
        fechaLanzamiento: new Date("2024-02-12"),
        generoMusical: "JAZZ",
        imagenPortadaURL: "/imagenes/albumes/cafe_jazz.jpg"
    },

    // RENATA CASTILLO
    {
        idArtista: idsArtistas[12],
        nombre: "Sin Miedo",
        fechaLanzamiento: new Date("2020-04-20"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/sin_miedo.jpg"
    },
    {
        idArtista: idsArtistas[12],
        nombre: "Nuevos Comienzos",
        fechaLanzamiento: new Date("2023-08-15"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/nuevos_comienzos.jpg"
    },

    // SEBASTIÁN LUNA
    {
        idArtista: idsArtistas[13],
        nombre: "Cenizas",
        fechaLanzamiento: new Date("2021-01-15"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/cenizas.jpg"
    },
    {
        idArtista: idsArtistas[13],
        nombre: "Tormenta",
        fechaLanzamiento: new Date("2024-05-20"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/tormenta.jpg"
    },

    // ELENA VARGAS
    {
        idArtista: idsArtistas[14],
        nombre: "Flores de Invierno",
        fechaLanzamiento: new Date("2020-11-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/flores_invierno.jpg"
    },
    {
        idArtista: idsArtistas[14],
        nombre: "El Otro Lado",
        fechaLanzamiento: new Date("2023-06-15"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/el_otro_lado.jpg"
    },

    // LOS ECOS DEL NORTE
    {
        idArtista: idsArtistas[15],
        nombre: "Luces de Medianoche",
        fechaLanzamiento: new Date("2020-11-01"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/luces_medianoche.jpg"
    },
    {
        idArtista: idsArtistas[15],
        nombre: "Fuego y Niebla",
        fechaLanzamiento: new Date("2023-06-14"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/fuego_niebla.jpg"
    },

    // HORIZONTE AZUL
    {
        idArtista: idsArtistas[16],
        nombre: "Cielos Lejanos",
        fechaLanzamiento: new Date("2021-02-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/cielos_lejanos.jpg"
    },
    {
        idArtista: idsArtistas[16],
        nombre: "Horizonte Infinito",
        fechaLanzamiento: new Date("2024-03-15"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/horizonte_infinito.jpg"
    },

    // VÉRTIGO
    {
        idArtista: idsArtistas[17],
        nombre: "Caída Libre",
        fechaLanzamiento: new Date("2020-07-20"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/caida_libre.jpg"
    },
    {
        idArtista: idsArtistas[17],
        nombre: "Gravedad",
        fechaLanzamiento: new Date("2023-10-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/gravedad.jpg"
    },

    // LUNA ELÉCTRICA
    {
        idArtista: idsArtistas[18],
        nombre: "Electricidad",
        fechaLanzamiento: new Date("2021-04-15"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/electricidad.jpg"
    },
    {
        idArtista: idsArtistas[18],
        nombre: "Desconexión",
        fechaLanzamiento: new Date("2024-07-20"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/desconexion.jpg"
    },

    // LOS VIAJEROS
    {
        idArtista: idsArtistas[19],
        nombre: "Rutas Perdidas",
        fechaLanzamiento: new Date("2020-03-12"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/rutas_perdidas.jpg"
    },
    {
        idArtista: idsArtistas[19],
        nombre: "Kilómetro Final",
        fechaLanzamiento: new Date("2023-09-20"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/kilometro_final.jpg"
    },

    // RITMO SALVAJE
    {
        idArtista: idsArtistas[20],
        nombre: "Instinto",
        fechaLanzamiento: new Date("2021-01-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/instinto.jpg"
    },
    {
        idArtista: idsArtistas[20],
        nombre: "Furia",
        fechaLanzamiento: new Date("2024-04-15"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/furia.jpg"
    },

    // NIEBLA ROJA
    {
        idArtista: idsArtistas[21],
        nombre: "Sombras",
        fechaLanzamiento: new Date("2020-06-20"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/sombras.jpg"
    },
    {
        idArtista: idsArtistas[21],
        nombre: "Rojo Carmesí",
        fechaLanzamiento: new Date("2023-12-15"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/rojo_carmesi.jpg"
    },

    // MAR ABIERTO
    {
        idArtista: idsArtistas[22],
        nombre: "Mareas",
        fechaLanzamiento: new Date("2021-06-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/mareas.jpg"
    },
    {
        idArtista: idsArtistas[22],
        nombre: "Océanos",
        fechaLanzamiento: new Date("2024-02-20"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/oceanos.jpg"
    },

    // NEÓN
    {
        idArtista: idsArtistas[23],
        nombre: "Luz Artificial",
        fechaLanzamiento: new Date("2020-08-15"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/luz_artificial.jpg"
    },
    {
        idArtista: idsArtistas[23],
        nombre: "Pulsaciones",
        fechaLanzamiento: new Date("2023-11-10"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/pulsaciones.jpg"
    },

    // LOS ERRANTES
    {
        idArtista: idsArtistas[24],
        nombre: "Tierra Extraña",
        fechaLanzamiento: new Date("2021-05-20"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/tierra_extrana.jpg"
    },
    {
        idArtista: idsArtistas[24],
        nombre: "Caminos",
        fechaLanzamiento: new Date("2024-06-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/caminos.jpg"
    },

    // PRISMA
    {
        idArtista: idsArtistas[25],
        nombre: "Fragmentos",
        fechaLanzamiento: new Date("2020-04-12"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/fragmentos.jpg"
    },
    {
        idArtista: idsArtistas[25],
        nombre: "Transparencia",
        fechaLanzamiento: new Date("2023-08-20"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/transparencia.jpg"
    },

    // FRECUENCIA CERO
    {
        idArtista: idsArtistas[26],
        nombre: "Ruido Blanco",
        fechaLanzamiento: new Date("2021-09-10"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/ruido_blanco.jpg"
    },
    {
        idArtista: idsArtistas[26],
        nombre: "Señales",
        fechaLanzamiento: new Date("2024-01-15"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/senales.jpg"
    },

    // JARDÍN LUNAR
    {
        idArtista: idsArtistas[27],
        nombre: "Jardines Secretos",
        fechaLanzamiento: new Date("2020-10-15"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/jardines_secretos.jpg"
    },
    {
        idArtista: idsArtistas[27],
        nombre: "Luz de Luna",
        fechaLanzamiento: new Date("2023-05-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/luz_de_luna.jpg"
    },

    // CÓDIGO SONORO
    {
        idArtista: idsArtistas[28],
        nombre: "Ondas",
        fechaLanzamiento: new Date("2021-07-15"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/ondas.jpg"
    },
    {
        idArtista: idsArtistas[28],
        nombre: "Resonancia",
        fechaLanzamiento: new Date("2024-03-10"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/resonancia.jpg"
    },

    // LOS ÚLTIMOS DÍAS
    {
        idArtista: idsArtistas[29],
        nombre: "El Último Verano",
        fechaLanzamiento: new Date("2020-12-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/ultimo_verano.jpg"
    },
    {
        idArtista: idsArtistas[29],
        nombre: "Días Grises",
        fechaLanzamiento: new Date("2023-10-20"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/dias_grises.jpg"
    }

]);

const idsAlbumes = resAlbumes.insertedIds;


db.canciones.insertMany([

    // =====================================
    // VALERIA SOLÍS
    // =====================================

    // Días de Sol - idsAlbumes[0]
    {
        idAlbum: idsAlbumes[0],
        titulo: "Amanecer",
        segundosDuracion: 195,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[0],
        titulo: "Brisa",
        segundosDuracion: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[0],
        titulo: "Tarde tranquila",
        segundosDuracion: 180,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Noches de Abril - idsAlbumes[1]
    {
        idAlbum: idsAlbumes[1],
        titulo: "Faroles",
        segundosDuracion: 224,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[1],
        titulo: "Lluvia suave",
        segundosDuracion: 188,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[1],
        titulo: "Hasta mañana",
        segundosDuracion: 202,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // MATEO RIVAS
    // =====================================

    // Primer Vuelo - idsAlbumes[2]
    {
        idAlbum: idsAlbumes[2],
        titulo: "Despegar",
        segundosDuracion: 198,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[2],
        titulo: "Nuevos Aires",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[2],
        titulo: "Sobre las nubes",
        segundosDuracion: 187,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Entre Mundos - idsAlbumes[3]
    {
        idAlbum: idsAlbumes[3],
        titulo: "Dos caminos",
        segundosDuracion: 205,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[3],
        titulo: "Sin fronteras",
        segundosDuracion: 220,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[3],
        titulo: "Volver a empezar",
        segundosDuracion: 192,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // CAMILA TORRES
    // =====================================

    // Colores del Alma - idsAlbumes[4]
    {
        idAlbum: idsAlbumes[4],
        titulo: "Azul profundo",
        segundosDuracion: 190,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[4],
        titulo: "Rojo pasión",
        segundosDuracion: 212,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[4],
        titulo: "Amarillo",
        segundosDuracion: 184,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Ecos del Corazón - idsAlbumes[5]
    {
        idAlbum: idsAlbumes[5],
        titulo: "Latidos",
        segundosDuracion: 201,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[5],
        titulo: "Recuerdos",
        segundosDuracion: 218,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[5],
        titulo: "Lo que queda",
        segundosDuracion: 193,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // DANIEL CRUZ
    // =====================================

    // Kilómetros - idsAlbumes[6]
    {
        idAlbum: idsAlbumes[6],
        titulo: "Carretera",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[6],
        titulo: "Motor encendido",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[6],
        titulo: "Destino final",
        segundosDuracion: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Sin Dirección - idsAlbumes[7]
    {
        idAlbum: idsAlbumes[7],
        titulo: "Perdido",
        segundosDuracion: 205,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[7],
        titulo: "En la oscuridad",
        segundosDuracion: 238,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[7],
        titulo: "Otra oportunidad",
        segundosDuracion: 210,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // SOFÍA NAVARRO
    // =====================================

    // Pequeños Instantes - idsAlbumes[8]
    {
        idAlbum: idsAlbumes[8],
        titulo: "Fotografías",
        segundosDuracion: 188,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[8],
        titulo: "Un café contigo",
        segundosDuracion: 202,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[8],
        titulo: "Domingo",
        segundosDuracion: 176,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Tiempo Perdido - idsAlbumes[9]
    {
        idAlbum: idsAlbumes[9],
        titulo: "Reloj detenido",
        segundosDuracion: 210,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[9],
        titulo: "Ayer",
        segundosDuracion: 195,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[9],
        titulo: "El último recuerdo",
        segundosDuracion: 220,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // ADRIÁN VEGA
    // =====================================

    // Circuitos - idsAlbumes[10]
    {
        idAlbum: idsAlbumes[10],
        titulo: "Conexión",
        segundosDuracion: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[10],
        titulo: "Máquina de sueños",
        segundosDuracion: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[10],
        titulo: "Pulso digital",
        segundosDuracion: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Frecuencia - idsAlbumes[11]
    {
        idAlbum: idsAlbumes[11],
        titulo: "Onda expansiva",
        segundosDuracion: 218,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[11],
        titulo: "Sincronía",
        segundosDuracion: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[11],
        titulo: "Apagar las luces",
        segundosDuracion: 250,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // =====================================
    // LUCÍA MONTES
    // =====================================

    // Melodías de Medianoche - idsAlbumes[12]
    {
        idAlbum: idsAlbumes[12],
        titulo: "Piano azul",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        idAlbum: idsAlbumes[12],
        titulo: "Luna llena",
        segundosDuracion: 245,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        idAlbum: idsAlbumes[12],
        titulo: "Improvisación",
        segundosDuracion: 260,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // Jazz en la Lluvia - idsAlbumes[13]
    {
        idAlbum: idsAlbumes[13],
        titulo: "Gotas de lluvia",
        segundosDuracion: 215,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        idAlbum: idsAlbumes[13],
        titulo: "Calle vacía",
        segundosDuracion: 238,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        idAlbum: idsAlbumes[13],
        titulo: "Último acorde",
        segundosDuracion: 252,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // =====================================
    // EMILIO SANTOS
    // =====================================

    // Voces del Silencio - idsAlbumes[14]
    {
        idAlbum: idsAlbumes[14],
        titulo: "Grito interior",
        segundosDuracion: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[14],
        titulo: "Sin palabras",
        segundosDuracion: 210,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[14],
        titulo: "Despertar",
        segundosDuracion: 240,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Punto de Partida - idsAlbumes[15]
    {
        idAlbum: idsAlbumes[15],
        titulo: "Volver al inicio",
        segundosDuracion: 218,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[15],
        titulo: "Sin temor",
        segundosDuracion: 230,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[15],
        titulo: "El camino",
        segundosDuracion: 205,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // MARIANA LEÓN
    // =====================================

    // Mariposas - idsAlbumes[16]
    {
        idAlbum: idsAlbumes[16],
        titulo: "Alas de papel",
        segundosDuracion: 190,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[16],
        titulo: "Volar contigo",
        segundosDuracion: 205,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[16],
        titulo: "Jardín de colores",
        segundosDuracion: 185,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Después del Invierno - idsAlbumes[17]
    {
        idAlbum: idsAlbumes[17],
        titulo: "Primavera",
        segundosDuracion: 210,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[17],
        titulo: "Días cálidos",
        segundosDuracion: 195,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[17],
        titulo: "Renacer",
        segundosDuracion: 220,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // NICOLÁS FUENTES
    // =====================================

    // Mapas - idsAlbumes[18]
    {
        idAlbum: idsAlbumes[18],
        titulo: "Punto cardinal",
        segundosDuracion: 200,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[18],
        titulo: "Caminos cruzados",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[18],
        titulo: "Norte",
        segundosDuracion: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Lugares Lejanos - idsAlbumes[19]
    {
        idAlbum: idsAlbumes[19],
        titulo: "La distancia",
        segundosDuracion: 225,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[19],
        titulo: "Horizonte",
        segundosDuracion: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[19],
        titulo: "Regreso a casa",
        segundosDuracion: 235,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // ISABELLA REYES
    // =====================================

    // Espejos - idsAlbumes[20]
    {
        idAlbum: idsAlbumes[20],
        titulo: "Reflejo",
        segundosDuracion: 195,
        numeroPista: 1,
        generoMusical: "RB"
    },
    {
        idAlbum: idsAlbumes[20],
        titulo: "Otra versión",
        segundosDuracion: 220,
        numeroPista: 2,
        generoMusical: "RB"
    },
    {
        idAlbum: idsAlbumes[20],
        titulo: "Miradas",
        segundosDuracion: 205,
        numeroPista: 3,
        generoMusical: "RB"
    },

    // Luz Interior - idsAlbumes[21]
    {
        idAlbum: idsAlbumes[21],
        titulo: "Brillo propio",
        segundosDuracion: 210,
        numeroPista: 1,
        generoMusical: "RB"
    },
    {
        idAlbum: idsAlbumes[21],
        titulo: "Sin miedo a amar",
        segundosDuracion: 225,
        numeroPista: 2,
        generoMusical: "RB"
    },
    {
        idAlbum: idsAlbumes[21],
        titulo: "Mi verdad",
        segundosDuracion: 190,
        numeroPista: 3,
        generoMusical: "RB"
    },

    // =====================================
    // GABRIEL MOLINA
    // =====================================

    // Blue Nights - idsAlbumes[22]
    {
        idAlbum: idsAlbumes[22],
        titulo: "Midnight Walk",
        segundosDuracion: 240,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        idAlbum: idsAlbumes[22],
        titulo: "Blue Moon",
        segundosDuracion: 255,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        idAlbum: idsAlbumes[22],
        titulo: "Last Drink",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // Café y Jazz - idsAlbumes[23]
    {
        idAlbum: idsAlbumes[23],
        titulo: "Una taza más",
        segundosDuracion: 215,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        idAlbum: idsAlbumes[23],
        titulo: "Conversaciones",
        segundosDuracion: 235,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        idAlbum: idsAlbumes[23],
        titulo: "A media noche",
        segundosDuracion: 250,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // =====================================
    // RENATA CASTILLO
    // =====================================

    // Sin Miedo - idsAlbumes[24]
    {
        idAlbum: idsAlbumes[24],
        titulo: "Libre",
        segundosDuracion: 195,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[24],
        titulo: "Sin cadenas",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[24],
        titulo: "Valiente",
        segundosDuracion: 200,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Nuevos Comienzos - idsAlbumes[25]
    {
        idAlbum: idsAlbumes[25],
        titulo: "Hoy comienza",
        segundosDuracion: 210,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[25],
        titulo: "Un nuevo sol",
        segundosDuracion: 190,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[25],
        titulo: "Sin mirar atrás",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // SEBASTIÁN LUNA
    // =====================================

    // Cenizas - idsAlbumes[26]
    {
        idAlbum: idsAlbumes[26],
        titulo: "Lo que quedó",
        segundosDuracion: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[26],
        titulo: "Fuego apagado",
        segundosDuracion: 240,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[26],
        titulo: "Renacer del polvo",
        segundosDuracion: 215,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Tormenta - idsAlbumes[27]
    {
        idAlbum: idsAlbumes[27],
        titulo: "Truenos",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[27],
        titulo: "Lluvia de fuego",
        segundosDuracion: 250,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[27],
        titulo: "Después del caos",
        segundosDuracion: 220,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // ELENA VARGAS
    // =====================================

    // Flores de Invierno - idsAlbumes[28]
    {
        idAlbum: idsAlbumes[28],
        titulo: "Nieve y pétalos",
        segundosDuracion: 190,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[28],
        titulo: "Frío en abril",
        segundosDuracion: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[28],
        titulo: "Flor de hielo",
        segundosDuracion: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // El Otro Lado - idsAlbumes[29]
    {
        idAlbum: idsAlbumes[29],
        titulo: "Puerta abierta",
        segundosDuracion: 215,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[29],
        titulo: "Más allá",
        segundosDuracion: 200,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[29],
        titulo: "Nuevo amanecer",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // LOS ECOS DEL NORTE
    // =====================================

    // Luces de Medianoche - idsAlbumes[30]
    {
        idAlbum: idsAlbumes[30],
        titulo: "Ecos en la ciudad",
        segundosDuracion: 240,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[30],
        titulo: "Asfalto",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[30],
        titulo: "Último tren",
        segundosDuracion: 252,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Fuego y Niebla - idsAlbumes[31]
    {
        idAlbum: idsAlbumes[31],
        titulo: "Chispa",
        segundosDuracion: 201,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[31],
        titulo: "Neblina",
        segundosDuracion: 228,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[31],
        titulo: "Horizonte rojo",
        segundosDuracion: 235,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // =====================================
    // HORIZONTE AZUL
    // =====================================

    // Cielos Lejanos - idsAlbumes[32]
    {
        idAlbum: idsAlbumes[32],
        titulo: "Nubes viajeras",
        segundosDuracion: 200,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[32],
        titulo: "Cielo abierto",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[32],
        titulo: "Viento del sur",
        segundosDuracion: 190,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Horizonte Infinito - idsAlbumes[33]
    {
        idAlbum: idsAlbumes[33],
        titulo: "Más lejos",
        segundosDuracion: 225,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[33],
        titulo: "Sin final",
        segundosDuracion: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[33],
        titulo: "El último cielo",
        segundosDuracion: 230,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // VÉRTIGO
    // =====================================

    // Caída Libre - idsAlbumes[34]
    {
        idAlbum: idsAlbumes[34],
        titulo: "Sin gravedad",
        segundosDuracion: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[34],
        titulo: "Al borde",
        segundosDuracion: 240,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[34],
        titulo: "Descontrol",
        segundosDuracion: 215,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Gravedad - idsAlbumes[35]
    {
        idAlbum: idsAlbumes[35],
        titulo: "Atracción",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[35],
        titulo: "Órbita",
        segundosDuracion: 245,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[35],
        titulo: "Caer contigo",
        segundosDuracion: 210,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // LUNA ELÉCTRICA
    // =====================================

    // Electricidad - idsAlbumes[36]
    {
        idAlbum: idsAlbumes[36],
        titulo: "Descarga",
        segundosDuracion: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[36],
        titulo: "Voltaje",
        segundosDuracion: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[36],
        titulo: "Energía nocturna",
        segundosDuracion: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Desconexión - idsAlbumes[37]
    {
        idAlbum: idsAlbumes[37],
        titulo: "Modo avión",
        segundosDuracion: 220,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[37],
        titulo: "Silencio digital",
        segundosDuracion: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[37],
        titulo: "Reiniciar",
        segundosDuracion: 250,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // =====================================
    // LOS VIAJEROS
    // =====================================

    // Rutas Perdidas - idsAlbumes[38]
    {
        idAlbum: idsAlbumes[38],
        titulo: "Maletas listas",
        segundosDuracion: 200,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[38],
        titulo: "Estación central",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[38],
        titulo: "Vagón vacío",
        segundosDuracion: 190,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Kilómetro Final - idsAlbumes[39]
    {
        idAlbum: idsAlbumes[39],
        titulo: "Última parada",
        segundosDuracion: 225,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[39],
        titulo: "Carreteras nuevas",
        segundosDuracion: 210,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[39],
        titulo: "Llegar a casa",
        segundosDuracion: 230,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // RITMO SALVAJE
    // =====================================

    // Instinto - idsAlbumes[40]
    {
        idAlbum: idsAlbumes[40],
        titulo: "Sin control",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[40],
        titulo: "Animal",
        segundosDuracion: 245,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[40],
        titulo: "Piel de acero",
        segundosDuracion: 220,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Furia - idsAlbumes[41]
    {
        idAlbum: idsAlbumes[41],
        titulo: "Explosión",
        segundosDuracion: 235,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[41],
        titulo: "Romper las reglas",
        segundosDuracion: 250,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[41],
        titulo: "Último golpe",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // NIEBLA ROJA
    // =====================================

    // Sombras - idsAlbumes[42]
    {
        idAlbum: idsAlbumes[42],
        titulo: "En la penumbra",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[42],
        titulo: "Espectros",
        segundosDuracion: 245,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[42],
        titulo: "Noche eterna",
        segundosDuracion: 220,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Rojo Carmesí - idsAlbumes[43]
    {
        idAlbum: idsAlbumes[43],
        titulo: "Sangre y fuego",
        segundosDuracion: 235,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[43],
        titulo: "Llamas",
        segundosDuracion: 250,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[43],
        titulo: "Después del fuego",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // =====================================
    // MAR ABIERTO
    // =====================================

    // Mareas - idsAlbumes[44]
    {
        idAlbum: idsAlbumes[44],
        titulo: "Agua salada",
        segundosDuracion: 195,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[44],
        titulo: "Arena",
        segundosDuracion: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[44],
        titulo: "Olas tranquilas",
        segundosDuracion: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Océanos - idsAlbumes[45]
    {
        idAlbum: idsAlbumes[45],
        titulo: "Mar profundo",
        segundosDuracion: 220,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[45],
        titulo: "Navegantes",
        segundosDuracion: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[45],
        titulo: "La última ola",
        segundosDuracion: 230,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // NEÓN
    // =====================================

    // Luz Artificial - idsAlbumes[46]
    {
        idAlbum: idsAlbumes[46],
        titulo: "Ciudad brillante",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[46],
        titulo: "Luces de neón",
        segundosDuracion: 245,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[46],
        titulo: "Noche sintética",
        segundosDuracion: 220,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Pulsaciones - idsAlbumes[47]
    {
        idAlbum: idsAlbumes[47],
        titulo: "Latido eléctrico",
        segundosDuracion: 235,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[47],
        titulo: "Ritmo artificial",
        segundosDuracion: 250,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[47],
        titulo: "Bajo la luz",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // =====================================
    // LOS ERRANTES
    // =====================================

    // Tierra Extraña - idsAlbumes[48]
    {
        idAlbum: idsAlbumes[48],
        titulo: "Pueblo fantasma",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[48],
        titulo: "Caminante",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[48],
        titulo: "Sin hogar",
        segundosDuracion: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Caminos - idsAlbumes[49]
    {
        idAlbum: idsAlbumes[49],
        titulo: "Cruce de caminos",
        segundosDuracion: 220,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[49],
        titulo: "Polvo en los zapatos",
        segundosDuracion: 235,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[49],
        titulo: "Sin destino",
        segundosDuracion: 210,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // =====================================
    // PRISMA
    // =====================================

    // Fragmentos - idsAlbumes[50]
    {
        idAlbum: idsAlbumes[50],
        titulo: "Piezas de cristal",
        segundosDuracion: 195,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[50],
        titulo: "Rompecabezas",
        segundosDuracion: 210,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[50],
        titulo: "Mil colores",
        segundosDuracion: 185,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Transparencia - idsAlbumes[51]
    {
        idAlbum: idsAlbumes[51],
        titulo: "Cristal",
        segundosDuracion: 215,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[51],
        titulo: "A través de ti",
        segundosDuracion: 200,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        idAlbum: idsAlbumes[51],
        titulo: "Reflejos de luz",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // =====================================
    // FRECUENCIA CERO
    // =====================================

    // Ruido Blanco - idsAlbumes[52]
    {
        idAlbum: idsAlbumes[52],
        titulo: "Interferencia",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[52],
        titulo: "Estática",
        segundosDuracion: 245,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[52],
        titulo: "Sin señal",
        segundosDuracion: 220,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Señales - idsAlbumes[53]
    {
        idAlbum: idsAlbumes[53],
        titulo: "Código perdido",
        segundosDuracion: 235,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[53],
        titulo: "Mensaje oculto",
        segundosDuracion: 250,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        idAlbum: idsAlbumes[53],
        titulo: "Frecuencia perdida",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // =====================================
    // JARDÍN LUNAR
    // =====================================

    // Jardines Secretos - idsAlbumes[54]
    {
        idAlbum: idsAlbumes[54],
        titulo: "Entre las flores",
        segundosDuracion: 190,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[54],
        titulo: "Mariposas nocturnas",
        segundosDuracion: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[54],
        titulo: "Raíces",
        segundosDuracion: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Luz de Luna - idsAlbumes[55]
    {
        idAlbum: idsAlbumes[55],
        titulo: "Noche plateada",
        segundosDuracion: 215,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[55],
        titulo: "Sueños de jardín",
        segundosDuracion: 200,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        idAlbum: idsAlbumes[55],
        titulo: "Bajo las estrellas",
        segundosDuracion: 225,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // =====================================
    // CÓDIGO SONORO
    // =====================================

    // Ondas - idsAlbumes[56]
    {
        idAlbum: idsAlbumes[56],
        titulo: "Señal de entrada",
        segundosDuracion: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[56],
        titulo: "Vibración",
        segundosDuracion: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[56],
        titulo: "Eco digital",
        segundosDuracion: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Resonancia - idsAlbumes[57]
    {
        idAlbum: idsAlbumes[57],
        titulo: "Reverberación",
        segundosDuracion: 220,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[57],
        titulo: "Onda sonora",
        segundosDuracion: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        idAlbum: idsAlbumes[57],
        titulo: "Última frecuencia",
        segundosDuracion: 250,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // =====================================
    // LOS ÚLTIMOS DÍAS
    // =====================================

    // El Último Verano - idsAlbumes[58]
    {
        idAlbum: idsAlbumes[58],
        titulo: "Sol de agosto",
        segundosDuracion: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[58],
        titulo: "Arena caliente",
        segundosDuracion: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[58],
        titulo: "Adiós al verano",
        segundosDuracion: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Días Grises - idsAlbumes[59]
    {
        idAlbum: idsAlbumes[59],
        titulo: "Cielo nublado",
        segundosDuracion: 220,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[59],
        titulo: "Última llamada",
        segundosDuracion: 235,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        idAlbum: idsAlbumes[59],
        titulo: "Cuando todo termine",
        segundosDuracion: 250,
        numeroPista: 3,
        generoMusical: "ROCK"
    }

]);