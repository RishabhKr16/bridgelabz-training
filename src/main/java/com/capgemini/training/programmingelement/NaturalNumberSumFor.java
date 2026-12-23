package com.capgemini.training.programmingelement;
import java.util.Scanner;
class NaturalNumberSumFor {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  long n=sc.nextLong(),sum=0;
  for(long i=1;i<=n;i++) sum+=i;
  long formula=n*(n+1)/2;
  System.out.println("Sum = "+sum);
  System.out.println("Formula = "+formula);
  sc.close();
 }
}
