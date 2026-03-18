package com.operatorinjava;

import java.util.Scanner;

public class ArithmeticEx {

public static void main(String[] args) {
		
//int a=20;
//int b=10;
//System.out.println("Add of a and b is:"+(a+b));
//System.out.println("sub of a and b is:"+(a-b));
//System.out.println("Mul of a and b is:"+(a*b));
//System.out.println("Div of a and b is:"+(a/b));
//System.out.println("Mod of a and b is:"+(a%b));

 //object 
 Scanner sc=new Scanner(System.in);
 
 //num1
 System.out.println("enter a value of num1:");
 int num1=sc.nextInt();
 
 //num2
 System.out.println("enter a value of num2:");
 int num2=sc.nextInt();
 
 //System.out.println("num1="+num1);
 //System.out.println("num2="+num2);
 
System.out.println("Add of num1 and num2 is:"+(num1+num2));
System.out.println("sub of num1 and num2 is:"+(num1-num2));
System.out.println("Mul of num1 and num2 is:"+(num1*num2));
System.out.println("Div of num1 and num2 is:"+(num1/num2));
System.out.println("Mod of num1 and num2 is:"+(num1%num2));

	}

}
