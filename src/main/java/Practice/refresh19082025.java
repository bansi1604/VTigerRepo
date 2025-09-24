package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class refresh19082025 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebElement ele=driver.findElement(By.xpath("//input[@type='text']"));
		Thread.sleep(2000);
		ele.sendKeys("abc@gmail.com");
		Thread.sleep(2000);
		driver.navigate().refresh();
		ele.sendKeys("abc@");
		

	}

}
