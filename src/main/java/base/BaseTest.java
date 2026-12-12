package base;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public abstract class BaseTest {
protected WebDriver driver;

@BeforeMethod (alwaysRun = true)
public void setup() {
	driver =new ChromeDriver();
	driver.manage().window().maximize();
	//driver.get("https://admin-demo.nopcommerce.com/login");
	driver.get("https://practicetestautomation.com/practice-test-login/");
	
}

public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
	String jsonContent =FileUtils.readFileToString(new File(System.getProperty("user.dir")+filePath),StandardCharsets.UTF_8);
	ObjectMapper mapper =new ObjectMapper();
	List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference <List<HashMap<String, String>>>(){});
	return data;
}

public void getScreenshot(String testname) throws IOException {
	TakesScreenshot ts = (TakesScreenshot)driver;
	File source = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File(System.getProperty("user.dir")+"//reports"+testname+".png");
	FileUtils.copyFile(source, dest);
	
}


@AfterMethod(alwaysRun = true)	
public void tearDown() {
	if(driver!=null) {
		driver.quit();
	}
}
}
