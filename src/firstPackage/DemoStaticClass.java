package firstPackage;

public class DemoStaticClass
{

	  static int x = 100;
	
	public static void printValx()
	{
		int y = 200;
		System.out.println(x);
		System.out.println(y);
	}
	
	public void meth2()
	{
		System.out.println("this is non static method");
	}
	
	
	public static void main(String[] args) {
		
		printValx();
		DemoStaticClass demoStaticClass = new DemoStaticClass();
		demoStaticClass.meth2();
		
		//System.out.println(demoStaticClass.x);
		
		System.out.println(x);
		
	}
	
}
