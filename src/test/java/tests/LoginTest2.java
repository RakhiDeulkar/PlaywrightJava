package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
//mvn exec:java -P run-cli -Dexec.args="codegen https://opensource-demo.orangehrmlive.com/"
//cmd
//mvn clean test                    --------------Full Suite
//mvn -Dtest=LoginTest test         --------------class
//mvn -Dtest=LoginTest2#test1 test  --------------method
//mvn clean test -DxmlSuiteFile=testng.xml
//Java -version
//mvn -version
//git --version

public class LoginTest2 extends BaseTest{
	@Test
	public void test(){	
		
		LoginPage loginPage= new LoginPage(page);
		HomePage homePage=new HomePage(page);
		
		test.info("Navigating to Login Page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("Adding Username");
		loginPage.addUsername("Admin");
		
		test.info("Adding Password");
		loginPage.addPassword("admin123");
		
		test.info("Clicking Login Button");
		loginPage.clickLoginButton();
		
		test.info("Checking Home Page");
		homePage.clickTimeLink();
			
	}
	
	@Test
	public void test1(){
		
	test.skip("Skipping the test");
	throw new SkipException("Skipping this test	");
	
	}
}
