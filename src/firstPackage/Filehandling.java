package firstPackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Filehandling 
{

	public static void readpropertiesfile() 
	{
		FileReader fr;
		try {
			fr = new FileReader("./TestData/config.properties");
			
			Properties prop = new Properties();
			
			
				try {
					prop.load(fr);
				} catch (IOException e) {
					e.printStackTrace();
				}
			
			
			System.out.println(prop.get("browser"));
			System.out.println(prop.get("url"));
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
			
		
		
		
			
		
		
		
		
	}
	
	
	public static void readdatafile() throws Exception
	{
		//File f = new File("C:\\TestData\\data.txt");  //file connection
	
			//FileReader fr = new FileReader("C:\\TestData\\data.txt");
			
			FileReader fr = new FileReader("./TestData/data.txt");
			
			int r = fr.read();
			
			while(r!=-1)
			{
			 System.out.print((char)r);
		 	 r = fr.read();
			}
		
	}
	
	public static void main(String[] args) throws Exception {
		
		readpropertiesfile();
		
	}
	
}
