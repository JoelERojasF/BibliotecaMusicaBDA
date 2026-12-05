/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

public class ConexionDAO implements IConexion {

    @Override
    public MongoDatabase conexion() {
        // Creamos el "traductor" automático para nuestras clases Java (POJOs)
        CodecRegistry pojoCodecRegistry = fromProviders(PojoCodecProvider.builder().automatic(true).build());

        // Combinamos nuestro traductor con el que MongoDB ya trae por defecto
        CodecRegistry codecRegistry = fromRegistries(MongoClientSettings.getDefaultCodecRegistry(), pojoCodecRegistry);

        // Configuramos la URL (Nota el : en lugar de / antes del puerto)
        ConnectionString cadenaConexion = new ConnectionString("mongodb://localhost:27017");

        // Empaquetamos toda la configuración
        MongoClientSettings clientsSettings = MongoClientSettings.builder()
                .applyConnectionString(cadenaConexion)
                .codecRegistry(codecRegistry)
                .build();

        // Conectamos y retornamos la base de datos lista para usarse
        MongoClient dbServer = MongoClients.create(clientsSettings);
        return dbServer.getDatabase("bibliotecaMusica");
    }
}