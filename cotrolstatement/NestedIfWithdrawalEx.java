package com.cotrolstatement;

import java.util.Scanner;

public class NestedIfWithdrawalEx {

	public static void main(String[] args) {
		
		
		
		        //Scanner sc=new Scanner(System.in);
		        //System.out.print("Enter your balance: ");
		        //double balance=sc.nextDouble();

		        //System.out.print("Enter withdrawal amount: ");
		        //double amount=sc.nextDouble();

		        //if (amount > 0) {
		            //if (amount <= balance) {
		                //balance -= amount;
		              //  System.out.println("Withdrawal successful. Remaining balance: " + balance);
		            //} else {
		            //    System.out.println("Insufficient balance.");
		          //  }
		        //} else {
		        //    System.out.println("Invalid amount. Please enter a positive value.");
		      //  }
		        
		        
		        
		        
		        
		        
		        
		        
		        int amount=1000;
				int pass=123;
				Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter a pass:");
				int Upass=sc.nextInt();
				if(pass==Upass)
				{
					System.out.println("enter amount to withdrawal:");
					int Wamount=sc.nextInt();
					if(Wamount<=amount)
					{
						amount=amount-Wamount;
						System.out.println("Amount withdraw and current amount:"+amount);
					}else
					{
						System.out.println("Invalid amount entered");
					}
				}
				else
				{
					System.out.println("Invalid pass!!!");
				}
		       
		    }
		}
	
		
		
	


	


