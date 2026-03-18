package com.interfaceEx;

public class Service22 implements Service11 {
	private double r;
	public Service22(double r)
	{
		this.r=r;
	}
	public double calculateArea() 
	{
		return Math.PI*r*r;
			
		}
	

}
