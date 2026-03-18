package comAddInheritance;

public class Add {
	
	int num1;
	int num2;
	
//	public Add()
//	{
//		
//	}

	public Add(int num1, int num2) {

		this.num1 = num1;
		this.num2 = num2;
	}
	public void displayAdd()
	{
		int c=num1+num2;
		System.out.println("Add is:"+c);
	}

}
