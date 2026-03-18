package com.exceptionhandling;

public class voting {
	
	public void vote(int age)
	{
		if(age<18)
		{
			throw new ArithmeticException("Not eligible to vote");
		}
		else
		{
			System.out.println("eligible to vote");
		}
	}

	public static void main(String[] args) {
   try
   {
		voting v=new voting();
		v.vote(19);
		
	}
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}

	}
}

