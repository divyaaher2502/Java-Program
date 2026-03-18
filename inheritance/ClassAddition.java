package com.inheritance;

public class ClassAddition extends ClassOperation 
{
	int num1,num2;
	ClassAddition(int a, int b,int num1,int num2) 
	{
        super(a, b);
        this.num1 =num1;
        this.num2 =num2;
    }

    void operationclass() 
    {
        System.out.println("Addition: " + (num1+num2));
        System.out.println("Subtraction: " + (num1-num2));
        System.out.println("Child Class");
        super.display();
    }

    

}
