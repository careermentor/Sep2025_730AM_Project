package firstPackage;

public class FirstClass 
{
	
	int a=10;
	float b = 20.5f;
	
	char c = 'X';
	boolean d = true;

	String name = "Java";
	
	public String automation = "Selenium";
	
	public void printValues()
	{
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(name);
		
	}
	
	 public void sum()
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println(c);
	}
	
	
	public static void main(String[] args) 
	{
		FirstClass fc = new FirstClass();
		
		fc.printValues();
		System.out.println(fc.automation);
		
		DemoStaticClass.printValx();
	}
	
}
