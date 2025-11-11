package maven;

import org.testng.annotations.Test;

public class MavenParameterTest2 {
	@Test
public void createmavenParameterTest() {
	String URL = System.getProperty("url");
	String BROWSER = System.getProperty("browser");
	String USERNAME = System.getProperty("username");
	String PASSWORD = System.getProperty("password");

	
	System.out.println(URL);
	System.out.println(BROWSER);
	System.out.println(USERNAME);
	System.out.println(PASSWORD);
}
	
	@Test
	public void modifymavenParameterTest() {
	System.out.println("execute modifycontactTest");
	}
	
}
