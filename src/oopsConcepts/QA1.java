package oopsConcepts;

import firstPackage.DemoStaticClass;

public class QA1 
{
	
	public int x = 500;
	
	public void sum(int a)
	{
		int b = a*a;
		System.out.println(b);
	}
	
	public void sum(String a)
	{
		System.out.println(a);
	}
	
	public void sum(int a, int b)  //method declaration
	{
		int c = a+b;
		System.out.println("This is sum of a&b: " + c);		//method body
		
	}
	
	public void sum(int a, int b, int c)
	{
		int d = a+b+c;
		System.out.println("This is sum of a&b&c: " + d);
		
	}
	
	public void sum(int a, float b)
	{
		float c = a+b;
		System.out.println("This is sum of a&b: " + c);
		
	}
	
	public void sum(float a, int b)
	{
		float c = a+b;
		System.out.println("This is sum of a&b: " + c);
		
	}
	
	
	public static void main(String[] args) {
		
		QA1 q1 = new QA1();
		//q1.sum(40, 50);  //1st method
		//q1.sum(30, 40, 50);
		
		
		DemoEncaps de = new DemoEncaps();
		System.out.println(de.getAge());
		
		System.out.println(de.getLoc());
		
		de.printAge();
		
		DemoStaticClass.printValx();
		
		q1.sum(20);
		
		q1.sum(null);  //output
		
	}
	

	
}
