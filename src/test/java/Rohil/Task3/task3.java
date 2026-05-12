package Rohil.Task3;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import io.qameta.allure.Description;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class task3 {
	WebDriver driver;
	Robot r;
	WebDriverWait wait;
	Select sle;
	Alert a;
	@BeforeClass
	public void Launch() {
		driver = new ChromeDriver();
		System.out.println("Browser Launched");
		driver.manage().window().maximize();
		driver.get("https://sk-silvers.netlify.app/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Website Loaded Successfully");
		
	}
	@Test(priority = 1)
	@Description("Test1")
	public void first() throws AWTException, InterruptedException {
		driver.findElement(By.id("navHome")).click();
		System.out.println("HomePage Visible");
		driver.findElement(By.id("navServices")).click();
		System.out.println("Service Page Visible");
		driver.findElement(By.id("navContact")).click();
		System.out.println("Contact Page Visible");
		driver.findElement(By.xpath("//span[@class='slider']")).click();
		System.out.println("Language Change to Tamil");
		driver.findElement(By.xpath("//span[@class='slider']")).click();
		System.out.println("Language Change to English");
	}
	@Test(priority = 2)
	@Description("Test2")
	public void second() throws InterruptedException, AWTException {
		driver.findElement(By.xpath("//a[@title='Call Us']")).click();
		Thread.sleep(2000);
		r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		System.out.println("Call Button Worked");
		String parent = driver.getWindowHandle();
		driver.findElement(By.xpath("//a[@title='WhatsApp']")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parent);
		System.out.println("WhatsApp Worked");
		driver.findElement(By.xpath("//a[@title='Instagram']")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parent);
		System.out.println("Instagram Worked");
		driver.findElement(By.xpath("//a[@title='Facebook']")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parent);
		System.out.println("Facebook Worked");
	}
	@Test(priority = 3)
	@Description("Test3")
	public void third() {
		driver.findElement(By.id("navServices")).click();
		driver.findElement(By.xpath("//span[@id='serviceCard1Btn']")).click();
		driver.findElement(By.xpath("//span[@id='serviceCard2Btn']")).click();
		driver.findElement(By.xpath("//span[@id='serviceCard3Btn']")).click();
		driver.findElement(By.xpath("//span[@id='serviceCard4Btn']")).click();
		driver.findElement(By.xpath("//span[@id='serviceCard5Btn']")).click();
		driver.findElement(By.xpath("//span[@id='serviceCard6Btn']")).click();
		System.out.println("ALl Service Button Worked");
	}
	@Test(priority =  4)
	@Description("Test4")
	public void fourth() {
		driver.findElement(By.id("navContact")).click();
		driver.findElement(By.id("name")).sendKeys("Santhosh");
		driver.findElement(By.id("email")).sendKeys("santhoshbmbj@mail.com");
		driver.findElement(By.id("phone")).sendKeys("9688635343");
		WebElement drop = driver.findElement(By.id("service"));
		sle = new Select(drop);
		sle.selectByVisibleText("Silver Buy");
		driver.findElement(By.id("message")).sendKeys("Buy Silver");
		driver.findElement(By.id("submitBtn")).click();
		a = driver.switchTo().alert();
		a.accept();
		System.out.println("Form Filled and Message sent");
	}
	@Test(priority =  5)
	@Description("Test5")
	public void fifth() {
		driver.findElement(By.id("navContact")).click();
		driver.findElement(By.id("name")).sendKeys("Santhosh");
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys("Santhoshbmbj");
		driver.findElement(By.id("phone")).sendKeys("9688635343");
		WebElement drop = driver.findElement(By.id("service"));
		sle = new Select(drop);
		sle.selectByVisibleText("Silver Buy");
		driver.findElement(By.id("message")).sendKeys("Buy Silver");
		driver.findElement(By.id("submitBtn")).click();
		System.out.println("Form Not Filled It Shows Error");
	}	
	@Test(priority = 6)
	@Description("Test6")
	public void sixth() throws InterruptedException {
		driver.findElement(By.id("navHome")).click();
		String parent = driver.getWindowHandle();
		driver.findElement(By.id("phoneNumber")).sendKeys("9688635343");
		driver.findElement(By.id("footerGetQuote")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parent);
		System.out.println("Footer Free Consultation works");
		driver.findElement(By.id("phoneNumber")).clear();
		driver.findElement(By.id("phoneNumber")).sendKeys("9688635");
		Thread.sleep(2000);
		driver.findElement(By.id("footerGetQuote")).click();
		System.out.println("It Shows Error for Negative");
	}
	@Test(priority = 7)
	@Description("Test7")
	public void seven() throws InterruptedException {
		driver.findElement(By.id("navHome")).click();
		driver.findElement(By.id("faqQ1")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("faqQ2")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("faqQ3")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("faqQ4")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("faqQ5")).click();
		System.out.println("All FQA button works");
		
	}
	@Test(priority = 8)
	@Description("Test8")
	public void eight() {
		driver.findElement(By.id("footerHome")).click();
		driver.findElement(By.id("footerServices")).click();
		driver.findElement(By.id("footerContact")).click();
		System.out.println("Footer Quick Link Works");
	}
	@Test(priority = 9 )
	@Description("Test9")
	public void nine() throws InterruptedException {
		driver.findElement(By.id("navHome")).click();
		driver.findElement(By.id("nextSlideBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("prevSlideBtn")).click();
		System.out.println("Customer Review forward & backward works");
	}
	@Test(priority = 10)
	@Description("Test10")
	public void ten() {
		driver.manage().window().setSize(new Dimension(812, 375));
		driver.manage().window().setSize(new Dimension(375, 812));
		driver.findElement(By.xpath("//a[@title='Call Us']")).isDisplayed();
		System.out.println("Call Button Visible in Mobile view");
		driver.findElement(By.xpath("//div[@id='mobileToggle']")).click();
		driver.findElement(By.linkText("Home")).click();
		driver.findElement(By.xpath("//div[@id='mobileToggle']")).click();
		driver.findElement(By.linkText("Services")).click();
		driver.findElement(By.xpath("//div[@id='mobileToggle']")).click();
		driver.findElement(By.linkText("Contact")).click();
		driver.findElement(By.xpath("//div[@id='mobileToggle']")).click();
		driver.findElement(By.xpath("//span[@class='slider']")).click();
		System.out.println("All pages works in mobile view");
	}
	@AfterClass
	public void quit() {
		driver.quit();
	}
}

