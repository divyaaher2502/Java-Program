package com.cotrolstatement;

import java.util.Scanner;

public class NestedIfEx {

	public static void main(String[] args) {

		int amount=1000;
		int pass=123;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a pass:");
		int Upass=sc.nextInt();
		if(pass==Upass)
		{
			System.out.println("enter amount to add:");
			int Uamount=sc.nextInt();
			if(Uamount>0)
			{
				amount=amount+Uamount;
				System.out.println("Amount add and current balance is"+amount);
			}else
			{
				System.out.println("Invalid amount");
			}
		}
		else
		{
			System.out.println("Invalid pass!!!");
		}
		
		
	}

}
