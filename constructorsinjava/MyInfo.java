package com.constructorsinjava;

public class MyInfo {
	
	int roll_no;
	String name;   // parameterized constructors
	
	MyInfo()
	{
		
	}
	
	MyInfo(int roll_no,String name)
	{
		this.roll_no=roll_no;
		this.name=name;
		
	}
	
	public void display()
	{
		System.out.println("Roll no:"+roll_no);
		System.out.println("Name:"+name);

	}
	public static void main(String[] args) {
		
		MyInfo m=new MyInfo(101,"divya");
	    m.display();
			
		
	}

	
		
	}


