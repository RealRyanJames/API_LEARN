package com.example.demo.DB;

public interface DB {
 boolean onConnection(String data);
 int args();
 String connectString();
}
