package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class BaseClass {
	public WebDriver driver;
	public Logger logger;
	public Properties prop;

	@BeforeClass
	@Parameters({ "os", "browser" })
	public void setup(String os, String browser) throws IOException {

		// loading config.properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		prop = new Properties();
		prop.load(file);

		logger = LogManager.getLogger(this.getClass());

		switch (browser.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		default:
			System.out.println("Invalid browser name...");
			return;
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //after adding properties 

		// driver.get("https://tutorialsninja.com/demo/");
		driver.get(prop.getProperty("appURL"));

		driver.manage().window().maximize();

	}

	@AfterClass
	public void teardown() {
		driver.quit();
	}

	public String randomString() {

		String genString = RandomStringUtils.randomAlphabetic(5);
		return genString;

	}

	public String randomNumbers() {

		String genNumber = RandomStringUtils.randomNumeric(10);
		return genNumber;

	}

	public String randomAlphaNumeric() {

		String genNumber = RandomStringUtils.randomNumeric(3);
		String genString = RandomStringUtils.randomAlphabetic(3);

		return (genString + "@" + genNumber);

	}

}
