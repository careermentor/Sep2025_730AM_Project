package oopsConcepts;

public class CallDemoInterface implements DemoInterface
{

	
	public void meth1() {
		System.out.println("This is method1 of interface");
	}

	
	public void meth2() {
		System.out.println("This is method2 of interface");
	}


	public void meth3() {
		System.out.println("This is method3 of interface");
	}

	
	public static void main(String[] args) {
		
		CallDemoInterface ci = new CallDemoInterface();
		ci.meth1();
		ci.meth2();
		ci.meth3();
	}
	
	
}
