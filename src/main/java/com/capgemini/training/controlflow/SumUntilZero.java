package com.capgemini.training.controlflow;
import java.util.Scanner;
class SumUntilZero {
 public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  int sum=0,n=1;
  while(n!=0) { n=sc.nextInt(); sum+=n; }
  System.out.println(sum);
  sc.close();
 }
}
