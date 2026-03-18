package com.interfaceEx;

public class ServiceImp implements Service1,Service2 {
	
	@Override
	public void mul(int a,int b)
	{
		System.out.println("mul of a and b is="+(a*b));
	}
	
	@Override
	public void div(int a,int b)
	{
		System.out.println("div of a and b is="+(a/b));
	}
	
	@Override
	public void add(int a,int b)
	{
		System.out.println("add of a and b is="+(a+b));
	}
	
	@Override
	public void sub(int a,int b)
	{
		System.out.println("sub of a and b is="+(a-b));
	}
	

}
