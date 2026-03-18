package com.exceptionhandling;

public class ThrowsEx {
	
	int a=10;
	int b=0;
	
	public void div() throws ArithmeticException
	{
		int c=a/b;
		System.out.println("Div of a and b is:"+c);
		

	}

	public static void main(String[] args) {
		
		try {
		ThrowsEx  t=new ThrowsEx();
		t.div();
;
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
	}
}
