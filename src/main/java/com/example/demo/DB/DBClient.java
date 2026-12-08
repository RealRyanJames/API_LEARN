package com.example.demo.DB;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class DBClient implements DB {

 private static String URI_CONNECTION = "mongodb://localhost:27017";

 @Override
 public boolean onConnection() {
  if (this.connectString().contains(URI_CONNECTION)) {
   try {
    MongoClient client = MongoClients.create(
     MongoClientSettings.builder()
      .applyConnectionString(new ConnectionString(this.connectString()))
      .build()
    );

    Document doc = new Document("_id", "Connected");

    MongoDatabase db = client.getDatabase("API");
    MongoCollection<Document> coll = db.getCollection("APICode");
    coll.insertOne(doc);
    return true;
   } catch (Exception ce) {
    System.out.println(ce.getMessage());
   }
  }

  return false;
 }

 @Override
 public int args() {
  return 0;
 }

 @Override
 public String connectString() {
  return URI_CONNECTION;
 }
}
