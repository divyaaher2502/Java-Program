package com.arraysinjava;

import java.util.Scanner;

public class Arraysex {

	public static void main(String[] args) {

//		int[] arr= {10,20,30,40,50};
//		
//		String[] str= {"divya","om","ram"};
//		
//		System.out.println("Index of 3rd element is="+arr[3]);
//		
//		System.out.println("Index of 3rd element is="+str[2]);
//
//		System.out.println("add of 0th and 2nd index is="+(arr[0]+arr[1]));
//
//		for(int i=0;i<arr.length;i++)
//		{
//			System.out.println(arr[i]);
//		}
//		
//		for(int i=0;i<arr.length;i++)
//		{
//			System.out.println(str[i]);
//		}
		
		
		
	
		
//		int sum=0;
//		for(int i=0;i<arr.length;i++)
//		{
//			sum=sum+arr[i];
//		}
//		
//		System.out.println(""+sum);
//		
		
		
		
//		        int[] arr = {1, 2, 3, 4, 5};
//		        int index = 2;
//		        System.out.println("Element at index "+index+ ":"+arr[index]);
	    
	
	
		
		int[] number= {10,20,30,40,50};
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a element to serach=");
		
		int num=sc.nextInt();
		
		for(int i=0;i<number.length;i++)
		{
			if(num==number[i])
			{
				System.out.println("Element is present at"+i+"th index");
				
			}
			System.out.println("element not found");
			
		}
	}
		
	}


