package com.encapsulation;

public class ClassB extends ClassA {
	
	public ClassB()
	{
		
	}

	public ClassB(int num1,int num2) 
	{
		super(num1, num2);
	}
	
	public void sub()
	{
		System.out.println("sub is"+(getNum1()-getNum2()));

	}

}
