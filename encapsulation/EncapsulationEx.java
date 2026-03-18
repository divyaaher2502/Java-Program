package com.encapsulation;


public class EncapsulationEx {
	
//	private int id;
//	private String name;
//	
//	public EncapsulationEx()
//	{
//		
//	}
//
//	public EncapsulationEx(int id, String name) 
//	{
//		super();
//		this.id = id;
//		this.name = name;
//	}
//	public void setId(int id)
//	{
//		this.id=id;
//		
//	}
//	public int getId()
//	{
//		return id;		
//	}
//	public void setName(String name)
//	{
//		this.name=name;
//		
//	}
//	public String getName()
//	{
//		return name;		
//	}
//	public void display()
//	{
//		System.out.println("Id="+id+""+"Name="+name);
//	}
//	
	
	private int roll_no;
	private String name;
	private String email_id;
	private int mobile_no;
	
	
	public EncapsulationEx()
	{
		
	}

	public EncapsulationEx(int roll_no, String name,String email_id,int mobile_no) 
	{
		super();
		this.roll_no=roll_no;
		this.name = name;
		this.email_id=email_id;
		this.mobile_no=mobile_no;
	}
	public void setId(int roll_no)
	{
		this.roll_no=roll_no;
		
	}
	public int getId()
	{
		return roll_no;		
	}
	public void setName(String name)
	{
		this.name=name;
		
	}
	public String getName()
	{
		return name;		
	}
	public void setEmail_id(String email_id)
	{
		this.email_id=email_id;
		
	}
	public String getEmail_id()
	{
		return email_id;		
	}
	public void setMobile_no(int mobile_no)
	{
		this.mobile_no=mobile_no;
		
	}
	public int getMobile_no()
	{
		return mobile_no;		
	}
	public void display()
	{
		System.out.println("Id="+roll_no+""+"Name="+name+""+"Email id="+email_id+""+"Mobile no="+mobile_no);
	}
	

}
