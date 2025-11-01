package oopsConcepts;

public class DemoEncaps 
{

	private int age = 40;
	
	private String loc = "Hyderabad";
	
	

	public void printAge()
	{
		
		System.out.println(age);
	}
	
	public static void main(String[] args) {
		
		DemoEncaps de = new DemoEncaps();
		//de.printAge();
		
		System.out.println(de.getAge());
		
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

	
	
}
