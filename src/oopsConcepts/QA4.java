package oopsConcepts;

public class QA4 extends QA2 implements QA3I
{


	public void div(int a, int b)
	{
		int c = a/b;
		System.out.println("This is division of a&b: " + c);
		
	}
	
	public static void main(String[] args) {
		
		QA4 q4 = new QA4();
		q4.div(40, 20);
		
		//q4.mul(30, 40);
		q4.sub(30, 40);
		
		//QA1 q1 = new QA1();
		//q4.sum(40, 50);
		q4.qa3im();
		q4.qa1im();
		
	}

	
	public void qa3im() {
		System.out.println("QA3I method");
		
	}
	
}
