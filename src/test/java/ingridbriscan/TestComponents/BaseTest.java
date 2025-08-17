package ingridbriscan.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ingridbriscan.pageObjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.InputStream;

public class BaseTest {
	
	public WebDriver driver;
	public LandingPage landingPage;
	
	
	public WebDriver initializeDriver() throws IOException
	{
		ChromeOptions options = new ChromeOptions();
		Properties prop = new Properties();
		// Try classpath first: place GlobalData.properties under src/main/resources/ingridbriscan/Resources/
		try (InputStream is = getClass().getClassLoader().getResourceAsStream("ingridbriscan/Resources/GlobalData.properties")) {
			if (is != null) {
				prop.load(is);
			} else {
				// Fallback for legacy layout, build a cross-platform path
				try (FileInputStream fis = new FileInputStream(
						System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "java"
								+ File.separator + "ingridbriscan" + File.separator + "Resources" + File.separator + "GlobalData.properties")) {
					prop.load(fis);
				}
			}
		}
		
		String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");
		
		if(browserName.contains("chrome"))
		{
			
			WebDriverManager.chromedriver().setup();
			if(browserName.contains("headless"))
			{
				options.addArguments("headless");
                driver.manage().window().setSize(new Dimension(1920,1080));
						
			}
			driver = new ChromeDriver(options);
			//add option for running in headless mode to make the window size to full screen
			driver.manage().window().setSize(new Dimension(1440,900));
		}
		
		else if (browserName.contains("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
		
		else if (browserName.contains("edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		return driver;
	
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//read json to string
	String jsonContent = 	FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
	
	//String to HashMap- Jackson Databind
	
	ObjectMapper mapper = new ObjectMapper();
	  List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
      });
	  return data;

	}
	
	
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		LocalDateTime currentDateTime = LocalDateTime.now();
		DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
		String formattedDateTime = currentDateTime.format(myFormatObj);
		
		File file = new File(System.getProperty("user.dir") + File.separator + "reports" + File.separator + testCaseName + formattedDateTime + ".png");
		FileUtils.copyFile(source, file);
		return file.getAbsolutePath();
				
	}
	
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException
	{
		driver = initializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() throws IOException
	{
		driver.close();
	}
	
	

}
