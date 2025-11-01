package oopsConcepts;

public class QA2 extends QA1
{

	int x = 100;
	
	public void printValueX()
	{
		final int x = 200;
		//x=300;
		
		System.out.println(x);  //200
		System.out.println(this.x); //100
		System.out.println(super.x); //500
		//super.sum(20, 30);
	}
	
	public void sum(int a, int b)  //method declaration
	{
		int c = a*a+b*b;
		System.out.println("This is sum of a&b: " + c);		//method body
		super.sum(20, 30);
	}
	

	public void sub(int a, int b)
	{
		int c = a-b;
		System.out.println("This is substraction of a&b: " + c);
		
	}
	
	public static void main(String[] args) {
		
		QA2 q2 = new QA2();
		
		q2.printValueX();
		q2.sum(20, 30);
		
		
	}

	
	public void qa1im() {
		System.out.println("QA1I method");
		
	}
	
}
