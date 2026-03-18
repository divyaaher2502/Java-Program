package com.encapsulation;

public class ClassA {
	
	private int num1;
	private int num2;
	
	public ClassA()
	{
		
	}

	public ClassA(int num1, int num2) {
		super();
		this.num1 = num1;
		this.num2 = num2;
	}
	
	public int getNum1() {
		return num1;
	}

	public void setNum1(int num1) {
		this.num1 = num1;
	}

	public int getNum2() {
		return num2;
	}

	public void setNum2(int num2) {
		this.num2 = num2;
	}

	public void add()
	{
		System.out.println("Add is"+(num1+num2));
	}
	
	

}
