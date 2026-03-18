package com.methodinjava;

public class MethodAllTypes {
	public void add()
	{
		int a=10;
		int b=20;
		System.out.println("Add of a and b is:"+(a+b));    //no parameter and no return
			
	}
	
	public void sub(int a,int b)
	{
		System.out.println("Sub of a and b is:"+(a-b));     //parameter and no return

	}
	
	public int mul(int a, int b)
	{
		int c=a+b;           //parameter and return
		return c;
		
	}
	public static void main(String[] args) {

		MethodAllTypes obj=new MethodAllTypes();
		obj.add();            //no parameter and no return
		obj.sub(100, 50);     //parameter and no return
		//int d=obj.mul(2, 2)
		
		System.out.println("Mul of a and b is: "+obj.mul(2, 2));   //parameter and return

		
	}

}
