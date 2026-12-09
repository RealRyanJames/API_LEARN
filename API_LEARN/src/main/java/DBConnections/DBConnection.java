package DBConnections;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

interface IConnections {

    void onConnectionStatus(String data);
}

public class DBConnection implements IConnections {

    private final String CONNECTION_STRING = "mongodb://localhost:27017";

    @Override
    public void onConnectionStatus(String data) {

        if (connectionString().contains(CONNECTION_STRING)) {

            MongoClient client = MongoClients.create(
                    MongoClientSettings.builder()
                            .applyConnectionString(new ConnectionString(connectionString())
                            ).build()
            );

            Document doc = new Document();
            doc.append("command", data);
            String data_Name = "CommandLinker";
            MongoDatabase db = client.getDatabase(data_Name);
            MongoCollection<Document> coll = db.getCollection("Command");
            coll.insertOne(doc);
        }
    }


    public String connectionString() {
        return CONNECTION_STRING;
    }
}
