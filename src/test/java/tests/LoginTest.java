package tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	@Test (groups = {"testGroup"},dataProvider ="getdata" )
	public void testLogin(HashMap<String, String> hmap1) {
	
	LoginPage loginPage =new LoginPage(driver);
	
	loginPage.enterUserName(hmap1.get("id"));
	loginPage.enterPassword(hmap1.get("pwd"));
	loginPage.clickLogin();
	String triltle =driver.getTitle();
	System.out.println("From develop branch");
	}
	
	
	@DataProvider
	public Object [][] getdata() throws IOException{
//		HashMap<String, String> hmap = new HashMap<String, String>();
//		hmap.put("id", "student");
//		hmap.put("pwd", "Password123");
//		
//		HashMap<String, String> hmap2 = new HashMap<String, String>();
//		hmap2.put("id", "student");
//		hmap2.put("pwd", "Password123");
		
		List<HashMap<String, String>> data = getJsonDataToMap("//src//test//java//data//dat.json");
		
		
		return new Object [][] {{data.get(0)},{data.get(1)}};
	}

}
