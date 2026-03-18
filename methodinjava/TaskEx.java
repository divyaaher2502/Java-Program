package com.methodinjava;

public class TaskEx {

	public void printTable(int num, int limit) 
	    {
	        System.out.println("Table of " + num + ":");
	        for (int i = 1; i <= limit; i++) 
	        
	        {
	            System.out.println(num + " * " + i + " = " + (num * i));
	        }
	    }
	public static void main(String[] args) 
	{
           TaskEx obj=new TaskEx();
		     obj.printTable(4, 15); // print table of 5 up to 10
		    }

		    
		    
	}


