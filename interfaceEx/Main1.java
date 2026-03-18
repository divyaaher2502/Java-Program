package com.interfaceEx;

public class Main1 {

	public static void main(String[] args) {

		Service11 s1=new Service22(5.0);
		Service11 s2=new ServiceImp1(4.0,6.0);
		
		System.out.println("Area of Service22="+s1.calculateArea());
		System.out.println("Area of ServiceImp1="+s2.calculateArea());
	}

}
