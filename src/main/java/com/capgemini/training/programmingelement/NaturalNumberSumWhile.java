package com.capgemini.training.programmingelement;
import java.util.Scanner;
class NaturalNumberSumWhile {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  long n=sc.nextLong(),i=1,sum=0;
  while(i<=n) { sum+=i; i++; }
  long formula=n*(n+1)/2;
  System.out.println("Sum = "+sum);
  System.out.println("Formula = "+formula);
  sc.close();
 }
}
