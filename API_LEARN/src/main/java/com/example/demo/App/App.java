package com.example.demo.App;

import com.example.States.MA.*;
import com.example.demo.DB.DBClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

interface IClient {
 String Callable();
}

@RestController
public class App implements IClient {

 @Override
 public String Callable() {
  return "<h2>I am Ryan, Learning Spring Boot</h2>";
 }

 @GetMapping("/")
 public String getHome() {
  MA ma = new MA();

  DBClient c = new DBClient();
  c.onConnection(
   "Name: " + ma.capitalName() + " " + "Population: " + ma.Population()
  );
  return this.Callable();
 }
}
