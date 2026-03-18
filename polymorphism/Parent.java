package com.polymorphism;

public class Parent {
	
	public void add(int a ,int b)  //Compile time polymorphism
	{
		System.out.println("Add of a and b="+(a+b));
		System.out.println("Calling from Parents");
	}
	public void add(int a ,int b,int c) //runtime polymorphism
	{
		System.out.println("Add of a and b and c="+(a+b+c));
	}
	
//	public static void main(String[] args) {
//		
//		Parent parent=new Parent();  //Compile time polymorphism
//		parent.add(100, 50);
//		parent.add(100, 100, 100);
//	}
	

}
