package com.methodinjava;

//import java.util.Scanner;

public class FactorialNumberEx {

//	public static void main(String[] args) {
//
//		        Scanner sc = new Scanner(System.in);
//		        System.out.print("Enter a number: ");
//		        
//		        int num = sc.nextInt();
//		        
//		        long fact = calculateFactorial(num);
//		        
//		        System.out.println("Factorial of " + num + " is: " + fact);
//		       
//		    }
//
//		    static long calculateFactorial(int n) 
//		    {
//		    	
//		        long fact = 1;
//		        
//		        for (int i = 1; i <= n; i++) 
//		        {
//		            fact=fact*i;
//		        }
//		        return fact;
	
	
	public void factorial(int num)
	{
		int fact=1;
		for(int i=1;i<=num;i++)
		{
			fact=i*fact;
			
		}
		System.out.println("factorial="+fact);
		    }

	

}
