package com.loopsinjava;

//import java.util.Scanner;

public class WhileLoopsEx {

	public static void main(String[] args) {

//		int n=10;
//		int i=1;
//		
//		while(i<=n)  //1<=10..........10<=10
//		{
//			System.out.println("divya aher"+i);
//			i++;
//		}
		
		//Even Odd number using while loops
		        
//		        int i=1;
//		        int end=10;
//		        
//		        while(i<=end)
//		        {
//		        if (i%2==0) {
//		            System.out.println(i + " is even.");
//		        } 
//		        else 
//		        {
//		            System.out.println(i + " is odd.");
//		        }
//		        i++;
//		        
//		        }
		
		
		//
		int num=123;
		int rev=0;
		
		while(num!=0)
		{
			int mod=num%10;
			rev=(rev*10)+mod;
			num=num/10;
		}
			System.out.println("Reverse number is:"+rev);
		
	     }   
	}


