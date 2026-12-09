package PraticeProjectOnSelenium;


import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class LoginPage {

    @Test(priority = 1)
    public void openGoogle() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.contains("Google"));
        driver.quit();
    }
    @Test(priority = 0)
    public void LoginPage() {
    	WebDriver driver =new ChromeDriver();
    	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    	String actTitle=driver.getTitle();
    	String ExpTitle="OrangeHRM";
    	driver.findElement(By.name("username")).sendKeys("Admin");
    	driver.findElement(By.name("password")).sendKeys("admin123");
    	driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
    	if(actTitle.equals(ExpTitle)) {
    		System.out.println("Title is correct");
    	}
    	else
    	{
    		System.out.println("Title is incorrect");
        	
    	}
    	
    	
}
}



