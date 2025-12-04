package org.backend.mongodbalexi.config;


import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoException;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseConfiguration {

    @Value("${spring.data.mongodb.srv}")
    private String srv;

    @Value("${spring.data.mongodb.username}")
    private String username;

    @Value("${spring.data.mongodb.password}")
    private String password;

    @Value("${spring.data.mongodb.host}")
    private String host;

    @Value("${spring.data.mongodb.database}")
    private String databaseName;

    @Bean
    public MongoClient mongoClient() {
        StringBuilder connectionString = new StringBuilder();
        connectionString.append(srv);
        connectionString.append("://");
        connectionString.append(username);
        connectionString.append(":");
        connectionString.append(password);
        connectionString.append("@");
        connectionString.append(host);
        connectionString.append("/");
        ServerApi serverApi = ServerApi.builder()
                .version(ServerApiVersion.V1)
                .build();

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(connectionString.toString()))
                .serverApi(serverApi)
                .build();

        MongoClient client = MongoClients.create(settings);

        // Test ping
        try {
            MongoDatabase database = client.getDatabase(databaseName);
            database.runCommand(new Document("ping", 1));
            System.out.println("Pinged your MongoDB deployment. Successfully connected!");
        } catch (MongoException e) {
            System.err.println("Unable to connect to MongoDB");
            e.printStackTrace();
        }

        return client;
    }
}
