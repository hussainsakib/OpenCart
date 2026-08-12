package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;


import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	protected  static WebDriver driver;
	protected Logger logger;
	protected Properties p;
	
	
	
	@BeforeClass(groups= {"Sanity","Regression","Master"})
	@Parameters({"browser", "os"})
	public void setUp(String br, String os) throws IOException {
		

		FileReader file = new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execute_env").equalsIgnoreCase("remote")) {
			
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			if(os.equalsIgnoreCase("windows")) {
				
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("Linux")) {
				
				capabilities.setPlatform(Platform.LINUX);
			}
			else {
				
				throw new RuntimeException("Invalid platform");
			}
			
			switch(br.toLowerCase()) {
			
			case "chrome":capabilities.setBrowserName("chrome");
			break;
			case "edge":capabilities.setBrowserName("MicrosoftEdge");
			break;
			case "firefox":capabilities.setBrowserName("firefox");
			break;
			default: throw new RuntimeException("invalid browser");
			}
			
			driver=new RemoteWebDriver(new URL("http://192.168.1.63:4444"), capabilities);
			
		}
		if(p.getProperty("execute_env").equalsIgnoreCase("local")) {
		
		switch(br.toLowerCase()) {
		
		case "chrome": driver=new ChromeDriver();
		break;
		case "edge": driver=new EdgeDriver();
		break;
		case "firefox": driver= new FirefoxDriver();
		break;
		default : throw new RuntimeException("Invalid browser");
		}
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
		
		
	}
	
	@AfterClass(groups= {"Sanity","Regression","Master"})
	public void tearDown() {
		
	driver.quit();
	}
	
public String randomString() {
		
		String randomString=RandomStringUtils.insecure().nextAlphabetic(5);
		return randomString;
	}
	
	public String randomNumber() {
		
		String randomNumber= RandomStringUtils.insecure().nextNumeric(10);
	return randomNumber;
	}
	
	public String alphaNumeric() {
		
		String alphaNumeric=RandomStringUtils.insecure().nextAlphanumeric(5);
				return alphaNumeric;
		
	}
	
	public String captureScreen(String tname) {
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot)driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenShots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		
		return targetFilePath;
		 
	}
	
}
