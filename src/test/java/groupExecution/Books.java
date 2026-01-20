package groupExecution;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Books {
	@Test(groups = "functional")
	public void twitter() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://x.com/home");
		driver.close();
	}

	@Test(groups = "functional")
	public void chatGpt() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://openai.com/index/chatgpt/");
		driver.close();
		fail("chatgpt");
	}
	
	@Test(groups = "functional")
		public void gemini() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://gemini.google.com/");
			driver.close();
		}
}
