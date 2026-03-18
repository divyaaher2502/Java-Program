package com.arraysinjava;

import java.util.Scanner;

public class ArrayEx {

	public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter array size: ");
		        int size = sc.nextInt();

		        int[] array = new int[size];

		        System.out.println("Enter array elements:");
		        for (int i = 0; i < size; i++) {
		            array[i] = sc.nextInt();
		        }

		        int sum = 0;
		        for (int num : array) {
		            sum += num;
		        }

		        System.out.println("Sum of array elements: " + sum);
		    }
		
		
	}


