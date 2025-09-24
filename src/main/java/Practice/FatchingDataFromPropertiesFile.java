package Practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FatchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		FileInputStream fis=new FileInputStream("C:\\Users\\Bansi\\Desktop\\TestData.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String URL=prop.getProperty("url");
		driver.get(URL);
		String UN=prop.getProperty("username");
		String pwd=prop.getProperty("password");
		System.out.println(UN);
		System.out.println(pwd);
	}

}
