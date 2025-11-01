package firstPackage;

public class Calculations 
{
	
	String name = "Java";
	
	
	public void test()
	{
		System.out.println("this is test method");
	}
	
	public void learnaddvmethod()
	{
		StringBuffer lang = new StringBuffer("Java");
		//lang.append("Core");
		
		
		System.out.println(name.toLowerCase());
		
		System.out.println(lang.reverse());
		
		lang.insert(0, "Core ");
		
		System.out.println(lang);
		
		lang.append(" Langaguge");
		
		System.out.println(lang);
		
		
		
	}
	
	public Calculations()
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println(c);
		
	}
	
	public Calculations(int a, int b)
	{
		this();
		int c = a+b;
		System.out.println(c);
	}
	
	public String sum()
	{
		int a = 20;
		float b = 30.5f;
		float c = a+b;
		String name = "java";
		
		System.out.println(c);
		
		return name;
	}

	public int add(int a, int b)
	{
		int c = a+b;
		System.out.println(c);
		return c;
	}
	
	
	//40,50,60
	
	//x = 40+50
	//x+60
	
	public static void main(String[] args)
	{
		Calculations cal1 = new Calculations(30, 40); //object of class  ///constructor will be called automatically
		//Calculations cal2 = new Calculations(); 
		
		//cal1.learnaddvmethod();
		
		//cal2.sum(); //50.5
		
		
		//int x = cal.add(40, cal.sum());  //90
		//cal.add(x, 60);
		
		//System.out.println(cal.sum());
		
	}
	
}
