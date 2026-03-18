package com.arraysinjava;

import java.util.Scanner;

public class ArraysNewKeywordEx {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		
		int[] arr=new int[5];
		
//		arr[0]=101;
//		arr[1]=102;
//		arr[2]=103;
//		arr[3]=104;
//		arr[4]=105;
//		
//		System.out.println(arr[2]);
		
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("enter element for"+i+"th index:");
			
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
	}

}
