package oopsConcepts;

public class QA3 extends QA1
{

	public QA3()
	{
		System.out.println("this is QA3 Constructor");
	}
	
	public void mul(int a, int b)
	{
		int c = a*b;
		System.out.println("This is multiplication of a&b: " + c);
		
	}
	
	public static void main(String[] args) {
		
		QA3 q3 = new QA3();
		q3.mul(30, 40);
		//q3.sub(30, 40);
		
		//QA1 q1 = new QA1();
		q3.sum(40, 50);
		
		System.out.println(q3.x);
	}
	
}
