package com.polymorphism;

public class Child extends Parent {
	
	public void add(int a ,int b) //runtime polymorphism
	{
		System.out.println("Add of a and b="+(a+b));
		System.out.println("Calling from Child");
	}
	
	

}
