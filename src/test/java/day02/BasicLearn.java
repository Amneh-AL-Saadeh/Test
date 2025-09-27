package day02;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasicLearn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		
		//open URL
		//driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		//driver.navigate().back();
		//open URL Method 2 
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("btn-make-appointment")).click();
		driver.findElement(By.name("username")).sendKeys("John Doe");
		driver.findElement(By.name("password")).sendKeys("ThisIsNotAPassword");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		driver.findElement(By.id("txt_visit_date")).sendKeys("16/01/2026");
		driver.findElement(By.id("btn-book-appointment")).click();
		//driver.findElement(By.linkText("info@katalon.com")).click();
		//driver.findElement(By.partialLinkText("info@")).click();
		String text = driver.findElement(By.tagName("h2")).getText();
		//String text =driver.findElement(By.tagName("h2")).getText();
		System.out.println(text);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		//driver.close();
		
	}

}


