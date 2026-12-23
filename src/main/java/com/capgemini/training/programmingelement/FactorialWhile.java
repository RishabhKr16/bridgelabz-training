package com.capgemini.training.programmingelement;
import java.util.Scanner;
class FactorialWhile {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt(),i=1;
  long fact=1;
  while(i<=n) { fact*=i; i++; }
  System.out.println("Factorial = "+fact);
  sc.close();
 }
}
