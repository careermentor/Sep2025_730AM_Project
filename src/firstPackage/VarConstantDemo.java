package firstPackage;

public class VarConstantDemo 
{

	int a = 20;  //global varibale
	
	final int b = 30;
	
	 public void sum()
		{
		
		// b=35;
		 
		final int a = 40;  //local variable
		// a=50;
			
			
			int c = this.a+b;
			System.out.println(c);
			
			System.out.println(a); //40
			System.out.println(this.a);  //differentiate between global variable and local variable
			
		}
	 
	 public void printVal()
	 {
		 System.out.println(a);  //20
		 System.out.println(b);  //
	 }
	 
	 public static void main(String[] args) 
	 {
	
		 VarConstantDemo cd = new VarConstantDemo();
		 cd.sum();
		 cd.printVal();
		 
		 System.out.println(cd.a);
		 
	}
	
}
