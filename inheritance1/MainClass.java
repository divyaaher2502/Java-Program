package com.inheritance1;

public class MainClass {

	public static void main(String[] args) {

		ClassD b=new ClassD();
		b.displayA();
		b.displayB();
		b.displayD();
		
		System.out.println("--------------------------");
		
		ClassC c=new ClassC();
		c.displayA();
		c.displayC();
		
		
	}

}
