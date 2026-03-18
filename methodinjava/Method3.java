package com.methodinjava;

public class Method3 {
	
	public int add(int a, int b)
	{
		int c=a+b;
		return c;
	}
	

	public static void main(String[] args) {
		
	Method3 ad=new Method3();
		
		int result=ad.add(20,10); //30
  
		System.out.println("Add a and b is:"+result);
		

	}

}
