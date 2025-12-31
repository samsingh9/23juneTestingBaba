package baseLibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseLibrary {

	@Test
	public void launchUrl()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://testingbaba.com/old");
	}
}
