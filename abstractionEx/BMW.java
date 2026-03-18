package com.abstractionEx;

public class BMW extends Car{
	
	@Override
	public void speed()
	{
		System.out.println("BMW having 320km/h");
	}
	@Override
	public void engine()
	{
		System.out.println("BMW having VB engine");
	}
	@Override
	public void colour()
	{
		System.out.println("BMW having black colour");
	}

}
