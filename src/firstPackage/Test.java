
package firstPackage;

public class Test {
	
	void display(Test obj) {
        System.out.println("Method called using: " + obj);
    }

    void show() {
        display(this); // passes current object
    }
    
    public static void main(String[] args) {
		
    	Test test = new Test();
    	test.display(test);
    	test.show();
	}

}
