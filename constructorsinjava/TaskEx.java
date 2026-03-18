package com.constructorsinjava;

public class TaskEx {
	
	    public TaskEx() {
	        System.out.println("Class name: " + getClass().getSimpleName());
	    }

	    public static void main(String[] args) {
	        TaskEx obj = new  TaskEx();
	        obj.myMethod();
	    }

	    void myMethod() {
	        System.out.println("Method name: " + Thread.currentThread().getStackTrace()[1].getMethodName());
	    }
	}
	

