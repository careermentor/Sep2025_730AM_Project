package secondPkg;

import firstPackage.FirstClass;
import firstPackage.SecondProgram;

public class ThirdClass
{

	public static void main(String[] args) {
		
		FirstClass fc = new FirstClass();
		fc.sum();
		//fc.printValues();
		System.out.println(fc.automation);
		
		SecondProgram sp = new SecondProgram();
		sp.main(args);
		
	}
	
}
