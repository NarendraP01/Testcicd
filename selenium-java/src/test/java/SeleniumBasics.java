import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class SeleniumBasics {

	
	public static void main(String[] args)
	{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		List<WebElement> list = driver.findElements(By.tagName("h1"));
		List<WebElement> list2 = driver.findElements(By.tagName("h3"));
		List<WebElement> list3 = driver.findElements(By.tagName("h3"));
		
	}
}
