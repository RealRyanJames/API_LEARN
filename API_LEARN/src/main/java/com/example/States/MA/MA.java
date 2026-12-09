package com.example.States.MA;

interface IMA {
 String capitalName();
 double Population();
}

public class MA implements IMA {

 @Override
 public String capitalName() {
  return "Boston";
 }

 @Override
 public double Population() {
  return 7.1;
 }
}
