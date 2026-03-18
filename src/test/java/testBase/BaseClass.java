package testBase;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
public static WebDriver driver;
public Logger logger; //Log4j
public Properties p;
	
	@BeforeClass(groups={"Regression", "Sanity", "Master"})
	@Parameters({"OS", "Browser"})
	public void setup(String OS, String br) throws IOException{
		FileReader file = new FileReader("./src/test/resources/config.properties");
		p= new Properties();
		p.load(file);
		logger = LogManager.getLogger(this.getClass());
		switch(br.toLowerCase()) {
		case "chrome" : driver = new ChromeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		default: System.out.println("Invalid Browser Name.."); return;
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("URL"));
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups={"Regression", "Sanity", "Master"})
	public void tearDown() {
		driver.quit();
	}
	
	public String captureScreen(String tname)throws IOException {
		String timeStamp=new SimpleDateFormat("yyyyMMddhhss").format(new Date());
		TakesScreenshot takesScreenshot=(TakesScreenshot)driver;
		File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname+"_"+timeStamp+".png";
		File targetFile=new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		
		return targetFilePath;
	}
	
	public String randomString() {
		@SuppressWarnings("deprecation")
		String generatedString =  RandomStringUtils.randomAlphabetic(5); // taking method from commonlang library to generate randomly string of 5 characters
		return generatedString;
	}  // userdefined Methods
	
	public String randomNumber() {
		@SuppressWarnings("deprecation")
		String generatednumber =  RandomStringUtils.randomNumeric(10); // taking method from commonlang library to generate randomly string of 5 characters
		return generatednumber;
	}
	
	public String randomAlphaNumeric() {
		@SuppressWarnings("deprecation")
		String generatedString =  RandomStringUtils.randomAlphabetic(3);
		String generatednumber =  RandomStringUtils.randomNumeric(3); // taking method from commonlang library to generate randomly string of 5 characters
		return (generatedString+generatednumber);
	}

}
