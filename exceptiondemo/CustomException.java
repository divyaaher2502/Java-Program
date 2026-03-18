package com.exceptiondemo;

public class CustomException 
{
		
	    public void div(int age) throws InvalidAgeException 
	    {
	        if (age < 18) 
	        {
	            throw new InvalidAgeException("not eligible");
	        } 
	        else 
	        {
	            System.out.println("eligible");
	        }
	    }

	    public static void main(String[] args) 
	    {
	        CustomException c = new CustomException();
	        try 
	        {
	            c.div(2);
	        } 
	        catch (InvalidAgeException e) 
	        {
	            System.out.println(e.getMessage());
	        }
	    }
	
}
