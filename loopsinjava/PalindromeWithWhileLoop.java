package com.loopsinjava;

//import java.util.Scanner;

public class PalindromeWithWhileLoop {

	public static void main(String[] args) {

		//Scanner sc=new Scanner(System.in);
		//System.out.println("Enter a number:");
		
		//int num=sc.nextInt();
		
		int num=123;
		int temp=num;
		int rev=0;
		
		while(num!=0)
		{
			int mod=num%10;
			rev=rev*10+mod;
			num=num/10;
			
		}
		if(temp==rev)
		{
			System.out.println("The number is palindrome:"+temp);
		}
		else
		{
			System.out.println("The number is Not a palindrome:"+temp);
		}
	}

}
