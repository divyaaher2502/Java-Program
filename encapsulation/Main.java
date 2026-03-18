package com.encapsulation;

public class Main {
	
	public static void main(String[] args) {
		
		EncapsulationEx e=new EncapsulationEx();
		e.setId(1);
		e.setName("Divu");
		e.setEmail_id("Divu@gmail.com");
		e.setMobile_no(1234567891);
		System.out.println(e.getId()+""+e.getName()+""+e.getEmail_id()+""+getMobile_no());
		
		
		e.display();
	}

	private static int getMobile_no() {
		// TODO Auto-generated method stub
		return 0;
	}

}
