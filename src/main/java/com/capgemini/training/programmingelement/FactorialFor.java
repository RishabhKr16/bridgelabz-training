package com.capgemini.training.programmingelement;
import java.util.Scanner;
class FactorialFor {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt();
  long fact=1;
  for(int i=1;i<=n;i++) fact*=i;
  System.out.println("Factorial = "+fact);
  sc.close();
 }
}
