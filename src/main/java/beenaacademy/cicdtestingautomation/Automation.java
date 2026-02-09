package beenaacademy.cicdtestingautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automation {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://beenacm-gkdea9frfddadzar.canadacentral-01.azurewebsites.net/webapp/");
		driver.manage().window().maximize();
		System.out.println(driver.findElement(By.tagName("h1")).getText());

	}

}
