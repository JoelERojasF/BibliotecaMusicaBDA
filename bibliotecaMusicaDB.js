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
        artistaId: idsArtistas[0],
        nombre: "Días de Sol",
        fechaLanzamiento: new Date("2022-04-12"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/dias_de_sol.jpg"
    },
    {
        artistaId: idsArtistas[0],
        nombre: "Noches de Abril",
        fechaLanzamiento: new Date("2024-02-20"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/noches_de_abril.jpg"
    },

    // MATEO RIVAS
    {
        artistaId: idsArtistas[1],
        nombre: "Primer Vuelo",
        fechaLanzamiento: new Date("2021-03-15"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/primer_vuelo.jpg"
    },
    {
        artistaId: idsArtistas[1],
        nombre: "Entre Mundos",
        fechaLanzamiento: new Date("2023-07-20"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/entre_mundos.jpg"
    },

    // CAMILA TORRES
    {
        artistaId: idsArtistas[2],
        nombre: "Colores del Alma",
        fechaLanzamiento: new Date("2020-05-10"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/colores_del_alma.jpg"
    },
    {
        artistaId: idsArtistas[2],
        nombre: "Ecos del Corazón",
        fechaLanzamiento: new Date("2023-09-18"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/ecos_del_corazon.jpg"
    },

    // DANIEL CRUZ
    {
        artistaId: idsArtistas[3],
        nombre: "Kilómetros",
        fechaLanzamiento: new Date("2021-02-14"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/kilometros.jpg"
    },
    {
        artistaId: idsArtistas[3],
        nombre: "Sin Dirección",
        fechaLanzamiento: new Date("2024-06-12"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/sin_direccion.jpg"
    },

    // SOFÍA NAVARRO
    {
        artistaId: idsArtistas[4],
        nombre: "Pequeños Instantes",
        fechaLanzamiento: new Date("2022-01-20"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/pequenos_instantes.jpg"
    },
    {
        artistaId: idsArtistas[4],
        nombre: "Tiempo Perdido",
        fechaLanzamiento: new Date("2024-04-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/tiempo_perdido.jpg"
    },

    // ADRIÁN VEGA
    {
        artistaId: idsArtistas[5],
        nombre: "Circuitos",
        fechaLanzamiento: new Date("2021-08-15"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/circuitos.jpg"
    },
    {
        artistaId: idsArtistas[5],
        nombre: "Frecuencia",
        fechaLanzamiento: new Date("2023-11-12"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/frecuencia.jpg"
    },

    // LUCÍA MONTES
    {
        artistaId: idsArtistas[6],
        nombre: "Melodías de Medianoche",
        fechaLanzamiento: new Date("2020-10-10"),
        generoMusical: "JAZZ",
        imagenPortadaURL: "/imagenes/albumes/melodias_medianoche.jpg"
    },
    {
        artistaId: idsArtistas[6],
        nombre: "Jazz en la Lluvia",
        fechaLanzamiento: new Date("2023-05-20"),
        generoMusical: "JAZZ",
        imagenPortadaURL: "/imagenes/albumes/jazz_lluvia.jpg"
    },

    // EMILIO SANTOS
    {
        artistaId: idsArtistas[7],
        nombre: "Voces del Silencio",
        fechaLanzamiento: new Date("2021-04-15"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/voces_silencio.jpg"
    },
    {
        artistaId: idsArtistas[7],
        nombre: "Punto de Partida",
        fechaLanzamiento: new Date("2024-08-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/punto_partida.jpg"
    },

    // MARIANA LEÓN
    {
        artistaId: idsArtistas[8],
        nombre: "Mariposas",
        fechaLanzamiento: new Date("2020-06-12"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/mariposas.jpg"
    },
    {
        artistaId: idsArtistas[8],
        nombre: "Después del Invierno",
        fechaLanzamiento: new Date("2023-10-15"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/despues_invierno.jpg"
    },

    // NICOLÁS FUENTES
    {
        artistaId: idsArtistas[9],
        nombre: "Mapas",
        fechaLanzamiento: new Date("2021-07-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/mapas.jpg"
    },
    {
        artistaId: idsArtistas[9],
        nombre: "Lugares Lejanos",
        fechaLanzamiento: new Date("2024-01-20"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/lugares_lejanos.jpg"
    },

    // ISABELLA REYES
    {
        artistaId: idsArtistas[10],
        nombre: "Espejos",
        fechaLanzamiento: new Date("2020-09-12"),
        generoMusical: "RB",
        imagenPortadaURL: "/imagenes/albumes/espejos.jpg"
    },
    {
        artistaId: idsArtistas[10],
        nombre: "Luz Interior",
        fechaLanzamiento: new Date("2023-12-10"),
        generoMusical: "RB",
        imagenPortadaURL: "/imagenes/albumes/luz_interior.jpg"
    },

    // GABRIEL MOLINA
    {
        artistaId: idsArtistas[11],
        nombre: "Blue Nights",
        fechaLanzamiento: new Date("2021-05-15"),
        generoMusical: "JAZZ",
        imagenPortadaURL: "/imagenes/albumes/blue_nights.jpg"
    },
    {
        artistaId: idsArtistas[11],
        nombre: "Café y Jazz",
        fechaLanzamiento: new Date("2024-02-12"),
        generoMusical: "JAZZ",
        imagenPortadaURL: "/imagenes/albumes/cafe_jazz.jpg"
    },

    // RENATA CASTILLO
    {
        artistaId: idsArtistas[12],
        nombre: "Sin Miedo",
        fechaLanzamiento: new Date("2020-04-20"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/sin_miedo.jpg"
    },
    {
        artistaId: idsArtistas[12],
        nombre: "Nuevos Comienzos",
        fechaLanzamiento: new Date("2023-08-15"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/nuevos_comienzos.jpg"
    },

    // SEBASTIÁN LUNA
    {
        artistaId: idsArtistas[13],
        nombre: "Cenizas",
        fechaLanzamiento: new Date("2021-01-15"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/cenizas.jpg"
    },
    {
        artistaId: idsArtistas[13],
        nombre: "Tormenta",
        fechaLanzamiento: new Date("2024-05-20"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/tormenta.jpg"
    },

    // ELENA VARGAS
    {
        artistaId: idsArtistas[14],
        nombre: "Flores de Invierno",
        fechaLanzamiento: new Date("2020-11-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/flores_invierno.jpg"
    },
    {
        artistaId: idsArtistas[14],
        nombre: "El Otro Lado",
        fechaLanzamiento: new Date("2023-06-15"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/el_otro_lado.jpg"
    },

    // LOS ECOS DEL NORTE
    {
        artistaId: idsArtistas[15],
        nombre: "Luces de Medianoche",
        fechaLanzamiento: new Date("2020-11-01"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/luces_medianoche.jpg"
    },
    {
        artistaId: idsArtistas[15],
        nombre: "Fuego y Niebla",
        fechaLanzamiento: new Date("2023-06-14"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/fuego_niebla.jpg"
    },

    // HORIZONTE AZUL
    {
        artistaId: idsArtistas[16],
        nombre: "Cielos Lejanos",
        fechaLanzamiento: new Date("2021-02-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/cielos_lejanos.jpg"
    },
    {
        artistaId: idsArtistas[16],
        nombre: "Horizonte Infinito",
        fechaLanzamiento: new Date("2024-03-15"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/horizonte_infinito.jpg"
    },

    // VÉRTIGO
    {
        artistaId: idsArtistas[17],
        nombre: "Caída Libre",
        fechaLanzamiento: new Date("2020-07-20"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/caida_libre.jpg"
    },
    {
        artistaId: idsArtistas[17],
        nombre: "Gravedad",
        fechaLanzamiento: new Date("2023-10-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/gravedad.jpg"
    },

    // LUNA ELÉCTRICA
    {
        artistaId: idsArtistas[18],
        nombre: "Electricidad",
        fechaLanzamiento: new Date("2021-04-15"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/electricidad.jpg"
    },
    {
        artistaId: idsArtistas[18],
        nombre: "Desconexión",
        fechaLanzamiento: new Date("2024-07-20"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/desconexion.jpg"
    },

    // LOS VIAJEROS
    {
        artistaId: idsArtistas[19],
        nombre: "Rutas Perdidas",
        fechaLanzamiento: new Date("2020-03-12"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/rutas_perdidas.jpg"
    },
    {
        artistaId: idsArtistas[19],
        nombre: "Kilómetro Final",
        fechaLanzamiento: new Date("2023-09-20"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/kilometro_final.jpg"
    },

    // RITMO SALVAJE
    {
        artistaId: idsArtistas[20],
        nombre: "Instinto",
        fechaLanzamiento: new Date("2021-01-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/instinto.jpg"
    },
    {
        artistaId: idsArtistas[20],
        nombre: "Furia",
        fechaLanzamiento: new Date("2024-04-15"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/furia.jpg"
    },

    // NIEBLA ROJA
    {
        artistaId: idsArtistas[21],
        nombre: "Sombras",
        fechaLanzamiento: new Date("2020-06-20"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/sombras.jpg"
    },
    {
        artistaId: idsArtistas[21],
        nombre: "Rojo Carmesí",
        fechaLanzamiento: new Date("2023-12-15"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/rojo_carmesi.jpg"
    },

    // MAR ABIERTO
    {
        artistaId: idsArtistas[22],
        nombre: "Mareas",
        fechaLanzamiento: new Date("2021-06-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/mareas.jpg"
    },
    {
        artistaId: idsArtistas[22],
        nombre: "Océanos",
        fechaLanzamiento: new Date("2024-02-20"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/oceanos.jpg"
    },

    // NEÓN
    {
        artistaId: idsArtistas[23],
        nombre: "Luz Artificial",
        fechaLanzamiento: new Date("2020-08-15"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/luz_artificial.jpg"
    },
    {
        artistaId: idsArtistas[23],
        nombre: "Pulsaciones",
        fechaLanzamiento: new Date("2023-11-10"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/pulsaciones.jpg"
    },

    // LOS ERRANTES
    {
        artistaId: idsArtistas[24],
        nombre: "Tierra Extraña",
        fechaLanzamiento: new Date("2021-05-20"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/tierra_extrana.jpg"
    },
    {
        artistaId: idsArtistas[24],
        nombre: "Caminos",
        fechaLanzamiento: new Date("2024-06-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/caminos.jpg"
    },

    // PRISMA
    {
        artistaId: idsArtistas[25],
        nombre: "Fragmentos",
        fechaLanzamiento: new Date("2020-04-12"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/fragmentos.jpg"
    },
    {
        artistaId: idsArtistas[25],
        nombre: "Transparencia",
        fechaLanzamiento: new Date("2023-08-20"),
        generoMusical: "POP",
        imagenPortadaURL: "/imagenes/albumes/transparencia.jpg"
    },

    // FRECUENCIA CERO
    {
        artistaId: idsArtistas[26],
        nombre: "Ruido Blanco",
        fechaLanzamiento: new Date("2021-09-10"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/ruido_blanco.jpg"
    },
    {
        artistaId: idsArtistas[26],
        nombre: "Señales",
        fechaLanzamiento: new Date("2024-01-15"),
        generoMusical: "ROCK_ALTERNATIVO",
        imagenPortadaURL: "/imagenes/albumes/senales.jpg"
    },

    // JARDÍN LUNAR
    {
        artistaId: idsArtistas[27],
        nombre: "Jardines Secretos",
        fechaLanzamiento: new Date("2020-10-15"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/jardines_secretos.jpg"
    },
    {
        artistaId: idsArtistas[27],
        nombre: "Luz de Luna",
        fechaLanzamiento: new Date("2023-05-10"),
        generoMusical: "INDIE",
        imagenPortadaURL: "/imagenes/albumes/luz_de_luna.jpg"
    },

    // CÓDIGO SONORO
    {
        artistaId: idsArtistas[28],
        nombre: "Ondas",
        fechaLanzamiento: new Date("2021-07-15"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/ondas.jpg"
    },
    {
        artistaId: idsArtistas[28],
        nombre: "Resonancia",
        fechaLanzamiento: new Date("2024-03-10"),
        generoMusical: "ELECTRONICA",
        imagenPortadaURL: "/imagenes/albumes/resonancia.jpg"
    },

    // LOS ÚLTIMOS DÍAS
    {
        artistaId: idsArtistas[29],
        nombre: "El Último Verano",
        fechaLanzamiento: new Date("2020-12-10"),
        generoMusical: "ROCK",
        imagenPortadaURL: "/imagenes/albumes/ultimo_verano.jpg"
    },
    {
        artistaId: idsArtistas[29],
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
        albumId: idsAlbumes[0],
        titulo: "Amanecer",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[0],
        titulo: "Brisa",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[0],
        titulo: "Tarde tranquila",
        duracionSegundos: 180,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Noches de Abril - idsAlbumes[1]
    {
        albumId: idsAlbumes[1],
        titulo: "Faroles",
        duracionSegundos: 224,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[1],
        titulo: "Lluvia suave",
        duracionSegundos: 188,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[1],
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
        titulo: "Despegar",
        duracionSegundos: 198,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[2],
        titulo: "Nuevos Aires",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[2],
        titulo: "Sobre las nubes",
        duracionSegundos: 187,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Entre Mundos - idsAlbumes[3]
    {
        albumId: idsAlbumes[3],
        titulo: "Dos caminos",
        duracionSegundos: 205,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[3],
        titulo: "Sin fronteras",
        duracionSegundos: 220,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[3],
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
        titulo: "Azul profundo",
        duracionSegundos: 190,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[4],
        titulo: "Rojo pasión",
        duracionSegundos: 212,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[4],
        titulo: "Amarillo",
        duracionSegundos: 184,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Ecos del Corazón - idsAlbumes[5]
    {
        albumId: idsAlbumes[5],
        titulo: "Latidos",
        duracionSegundos: 201,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[5],
        titulo: "Recuerdos",
        duracionSegundos: 218,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[5],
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
        titulo: "Carretera",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[6],
        titulo: "Motor encendido",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[6],
        titulo: "Destino final",
        duracionSegundos: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Sin Dirección - idsAlbumes[7]
    {
        albumId: idsAlbumes[7],
        titulo: "Perdido",
        duracionSegundos: 205,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[7],
        titulo: "En la oscuridad",
        duracionSegundos: 238,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[7],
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
        titulo: "Fotografías",
        duracionSegundos: 188,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[8],
        titulo: "Un café contigo",
        duracionSegundos: 202,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[8],
        titulo: "Domingo",
        duracionSegundos: 176,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Tiempo Perdido - idsAlbumes[9]
    {
        albumId: idsAlbumes[9],
        titulo: "Reloj detenido",
        duracionSegundos: 210,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[9],
        titulo: "Ayer",
        duracionSegundos: 195,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[9],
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
        titulo: "Conexión",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[10],
        titulo: "Máquina de sueños",
        duracionSegundos: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[10],
        titulo: "Pulso digital",
        duracionSegundos: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Frecuencia - idsAlbumes[11]
    {
        albumId: idsAlbumes[11],
        titulo: "Onda expansiva",
        duracionSegundos: 218,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[11],
        titulo: "Sincronía",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[11],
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
        titulo: "Piano azul",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[12],
        titulo: "Luna llena",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[12],
        titulo: "Improvisación",
        duracionSegundos: 260,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // Jazz en la Lluvia - idsAlbumes[13]
    {
        albumId: idsAlbumes[13],
        titulo: "Gotas de lluvia",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[13],
        titulo: "Calle vacía",
        duracionSegundos: 238,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[13],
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
        titulo: "Grito interior",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[14],
        titulo: "Sin palabras",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[14],
        titulo: "Despertar",
        duracionSegundos: 240,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Punto de Partida - idsAlbumes[15]
    {
        albumId: idsAlbumes[15],
        titulo: "Volver al inicio",
        duracionSegundos: 218,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[15],
        titulo: "Sin temor",
        duracionSegundos: 230,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[15],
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
        titulo: "Alas de papel",
        duracionSegundos: 190,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[16],
        titulo: "Volar contigo",
        duracionSegundos: 205,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[16],
        titulo: "Jardín de colores",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Después del Invierno - idsAlbumes[17]
    {
        albumId: idsAlbumes[17],
        titulo: "Primavera",
        duracionSegundos: 210,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[17],
        titulo: "Días cálidos",
        duracionSegundos: 195,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[17],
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
        titulo: "Punto cardinal",
        duracionSegundos: 200,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[18],
        titulo: "Caminos cruzados",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[18],
        titulo: "Norte",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Lugares Lejanos - idsAlbumes[19]
    {
        albumId: idsAlbumes[19],
        titulo: "La distancia",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[19],
        titulo: "Horizonte",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[19],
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
        titulo: "Reflejo",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "RB"
    },
    {
        albumId: idsAlbumes[20],
        titulo: "Otra versión",
        duracionSegundos: 220,
        numeroPista: 2,
        generoMusical: "RB"
    },
    {
        albumId: idsAlbumes[20],
        titulo: "Miradas",
        duracionSegundos: 205,
        numeroPista: 3,
        generoMusical: "RB"
    },

    // Luz Interior - idsAlbumes[21]
    {
        albumId: idsAlbumes[21],
        titulo: "Brillo propio",
        duracionSegundos: 210,
        numeroPista: 1,
        generoMusical: "RB"
    },
    {
        albumId: idsAlbumes[21],
        titulo: "Sin miedo a amar",
        duracionSegundos: 225,
        numeroPista: 2,
        generoMusical: "RB"
    },
    {
        albumId: idsAlbumes[21],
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
        titulo: "Midnight Walk",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[22],
        titulo: "Blue Moon",
        duracionSegundos: 255,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[22],
        titulo: "Last Drink",
        duracionSegundos: 225,
        numeroPista: 3,
        generoMusical: "JAZZ"
    },

    // Café y Jazz - idsAlbumes[23]
    {
        albumId: idsAlbumes[23],
        titulo: "Una taza más",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[23],
        titulo: "Conversaciones",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "JAZZ"
    },
    {
        albumId: idsAlbumes[23],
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
        titulo: "Libre",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[24],
        titulo: "Sin cadenas",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[24],
        titulo: "Valiente",
        duracionSegundos: 200,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Nuevos Comienzos - idsAlbumes[25]
    {
        albumId: idsAlbumes[25],
        titulo: "Hoy comienza",
        duracionSegundos: 210,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[25],
        titulo: "Un nuevo sol",
        duracionSegundos: 190,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[25],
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
        titulo: "Lo que quedó",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[26],
        titulo: "Fuego apagado",
        duracionSegundos: 240,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[26],
        titulo: "Renacer del polvo",
        duracionSegundos: 215,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Tormenta - idsAlbumes[27]
    {
        albumId: idsAlbumes[27],
        titulo: "Truenos",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[27],
        titulo: "Lluvia de fuego",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[27],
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
        titulo: "Nieve y pétalos",
        duracionSegundos: 190,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[28],
        titulo: "Frío en abril",
        duracionSegundos: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[28],
        titulo: "Flor de hielo",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // El Otro Lado - idsAlbumes[29]
    {
        albumId: idsAlbumes[29],
        titulo: "Puerta abierta",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[29],
        titulo: "Más allá",
        duracionSegundos: 200,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[29],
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
        titulo: "Ecos en la ciudad",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[30],
        titulo: "Asfalto",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[30],
        titulo: "Último tren",
        duracionSegundos: 252,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Fuego y Niebla - idsAlbumes[31]
    {
        albumId: idsAlbumes[31],
        titulo: "Chispa",
        duracionSegundos: 201,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[31],
        titulo: "Neblina",
        duracionSegundos: 228,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[31],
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
        titulo: "Nubes viajeras",
        duracionSegundos: 200,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[32],
        titulo: "Cielo abierto",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[32],
        titulo: "Viento del sur",
        duracionSegundos: 190,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Horizonte Infinito - idsAlbumes[33]
    {
        albumId: idsAlbumes[33],
        titulo: "Más lejos",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[33],
        titulo: "Sin final",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[33],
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
        titulo: "Sin gravedad",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[34],
        titulo: "Al borde",
        duracionSegundos: 240,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[34],
        titulo: "Descontrol",
        duracionSegundos: 215,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Gravedad - idsAlbumes[35]
    {
        albumId: idsAlbumes[35],
        titulo: "Atracción",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[35],
        titulo: "Órbita",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[35],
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
        titulo: "Descarga",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[36],
        titulo: "Voltaje",
        duracionSegundos: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[36],
        titulo: "Energía nocturna",
        duracionSegundos: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Desconexión - idsAlbumes[37]
    {
        albumId: idsAlbumes[37],
        titulo: "Modo avión",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[37],
        titulo: "Silencio digital",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[37],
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
        titulo: "Maletas listas",
        duracionSegundos: 200,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[38],
        titulo: "Estación central",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[38],
        titulo: "Vagón vacío",
        duracionSegundos: 190,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Kilómetro Final - idsAlbumes[39]
    {
        albumId: idsAlbumes[39],
        titulo: "Última parada",
        duracionSegundos: 225,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[39],
        titulo: "Carreteras nuevas",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[39],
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
        titulo: "Sin control",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[40],
        titulo: "Animal",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[40],
        titulo: "Piel de acero",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Furia - idsAlbumes[41]
    {
        albumId: idsAlbumes[41],
        titulo: "Explosión",
        duracionSegundos: 235,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[41],
        titulo: "Romper las reglas",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[41],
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
        titulo: "En la penumbra",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[42],
        titulo: "Espectros",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[42],
        titulo: "Noche eterna",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Rojo Carmesí - idsAlbumes[43]
    {
        albumId: idsAlbumes[43],
        titulo: "Sangre y fuego",
        duracionSegundos: 235,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[43],
        titulo: "Llamas",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[43],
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
        titulo: "Agua salada",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[44],
        titulo: "Arena",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[44],
        titulo: "Olas tranquilas",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Océanos - idsAlbumes[45]
    {
        albumId: idsAlbumes[45],
        titulo: "Mar profundo",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[45],
        titulo: "Navegantes",
        duracionSegundos: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[45],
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
        titulo: "Ciudad brillante",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[46],
        titulo: "Luces de neón",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[46],
        titulo: "Noche sintética",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Pulsaciones - idsAlbumes[47]
    {
        albumId: idsAlbumes[47],
        titulo: "Latido eléctrico",
        duracionSegundos: 235,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[47],
        titulo: "Ritmo artificial",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[47],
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
        titulo: "Pueblo fantasma",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[48],
        titulo: "Caminante",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[48],
        titulo: "Sin hogar",
        duracionSegundos: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Caminos - idsAlbumes[49]
    {
        albumId: idsAlbumes[49],
        titulo: "Cruce de caminos",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[49],
        titulo: "Polvo en los zapatos",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[49],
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
        titulo: "Piezas de cristal",
        duracionSegundos: 195,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[50],
        titulo: "Rompecabezas",
        duracionSegundos: 210,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[50],
        titulo: "Mil colores",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "POP"
    },

    // Transparencia - idsAlbumes[51]
    {
        albumId: idsAlbumes[51],
        titulo: "Cristal",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[51],
        titulo: "A través de ti",
        duracionSegundos: 200,
        numeroPista: 2,
        generoMusical: "POP"
    },
    {
        albumId: idsAlbumes[51],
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
        titulo: "Interferencia",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[52],
        titulo: "Estática",
        duracionSegundos: 245,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[52],
        titulo: "Sin señal",
        duracionSegundos: 220,
        numeroPista: 3,
        generoMusical: "ROCK_ALTERNATIVO"
    },

    // Señales - idsAlbumes[53]
    {
        albumId: idsAlbumes[53],
        titulo: "Código perdido",
        duracionSegundos: 235,
        numeroPista: 1,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[53],
        titulo: "Mensaje oculto",
        duracionSegundos: 250,
        numeroPista: 2,
        generoMusical: "ROCK_ALTERNATIVO"
    },
    {
        albumId: idsAlbumes[53],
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
        titulo: "Entre las flores",
        duracionSegundos: 190,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[54],
        titulo: "Mariposas nocturnas",
        duracionSegundos: 205,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[54],
        titulo: "Raíces",
        duracionSegundos: 185,
        numeroPista: 3,
        generoMusical: "INDIE"
    },

    // Luz de Luna - idsAlbumes[55]
    {
        albumId: idsAlbumes[55],
        titulo: "Noche plateada",
        duracionSegundos: 215,
        numeroPista: 1,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[55],
        titulo: "Sueños de jardín",
        duracionSegundos: 200,
        numeroPista: 2,
        generoMusical: "INDIE"
    },
    {
        albumId: idsAlbumes[55],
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
        titulo: "Señal de entrada",
        duracionSegundos: 240,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[56],
        titulo: "Vibración",
        duracionSegundos: 225,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[56],
        titulo: "Eco digital",
        duracionSegundos: 255,
        numeroPista: 3,
        generoMusical: "ELECTRONICA"
    },

    // Resonancia - idsAlbumes[57]
    {
        albumId: idsAlbumes[57],
        titulo: "Reverberación",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[57],
        titulo: "Onda sonora",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ELECTRONICA"
    },
    {
        albumId: idsAlbumes[57],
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
        titulo: "Sol de agosto",
        duracionSegundos: 230,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[58],
        titulo: "Arena caliente",
        duracionSegundos: 215,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[58],
        titulo: "Adiós al verano",
        duracionSegundos: 245,
        numeroPista: 3,
        generoMusical: "ROCK"
    },

    // Días Grises - idsAlbumes[59]
    {
        albumId: idsAlbumes[59],
        titulo: "Cielo nublado",
        duracionSegundos: 220,
        numeroPista: 1,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[59],
        titulo: "Última llamada",
        duracionSegundos: 235,
        numeroPista: 2,
        generoMusical: "ROCK"
    },
    {
        albumId: idsAlbumes[59],
        titulo: "Cuando todo termine",
        duracionSegundos: 250,
        numeroPista: 3,
        generoMusical: "ROCK"
    }

]);
