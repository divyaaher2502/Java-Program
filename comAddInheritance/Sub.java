package comAddInheritance;

public class Sub extends Add{
	
	int a;
	int b;
	
//	public Sub()
//	{
//		
//	}

	public Sub(int num1,int num2,int a, int b) {
		super(num1,num2);
		this.a = a;
		this.b = b;
	}

	public void displaySub() 
	{
		System.out.println("Sub is:"+(a-b));
		System.out.println("Sub 2 is:"+(num1-num2));
	}
}
