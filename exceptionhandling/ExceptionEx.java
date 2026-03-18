package com.exceptionhandling;

public class ExceptionEx {

	public static void main(String[] args) {

		int a=10;
		int b=0;
		
		try
		{
		int c=a/b;
		
		System.out.println("div od a and b is:"+c);
		}
		catch(Exception e)
		{
			//e.printStackTrace();
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("abc");
		}
	}

}
