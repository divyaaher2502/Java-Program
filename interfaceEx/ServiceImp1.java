package com.interfaceEx;

public class ServiceImp1 implements Service11 {
	
	private double length;
	private double width;
	 public ServiceImp1(double length,double width)
	 {
		 this.length=length;
		 this.width=width;
		 
	 }
	 public double calculateArea()
	 {
		 return length*width;
		 
	 }

}
