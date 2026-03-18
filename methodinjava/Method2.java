package com.methodinjava;

public class Method2 
{
//	public void display()    // parameter , no return
//	{
//	System.out.println("I am calling from add method");
//	}
	public void sub(int a, int b)
	{
		System.out.println("Sub of a and b="+(a-b));
	}

	public static void main(String[] args) {

		Method2 a=new Method2();
		a.sub(20,10); //parameter , no return
	}

}
