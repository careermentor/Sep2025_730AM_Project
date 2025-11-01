package oopsConcepts;

public class MyOwnClass extends DemoAbsClass
{

	
	public void meth2() 
	{
		System.out.println("this is my password");
		
	}

	
	public static void main(String[] args) {
		
		MyOwnClass moc = new MyOwnClass();
		moc.meth2();
		moc.meth1();
		
		
	}
	
}
