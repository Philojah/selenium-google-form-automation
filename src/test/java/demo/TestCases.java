package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.SeleniumCdpConnection;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
import java.util.List;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrapperObj =new Wrappers();
    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @Test
    public void TestCase01() throws InterruptedException{
        String formLink= "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform";
        Assert.assertTrue(wrapperObj.OpenForm(driver,formLink),"Form not opened as expected");
        WebElement name=driver.findElement(By.xpath("//div[@id='i1']/following::input[1]"));
        Assert.assertTrue(wrapperObj.EnterText(driver,name,"Crio Learner"), "Not able to Enter Name");
        WebElement textBox2 = driver.findElement(By.xpath("//div[@class='Pc9Gce Wic03c']/child::textarea"));
        String practice= "I want to be the best QA Engineer!" + wrapperObj.getEpochTime();
        Assert.assertTrue(wrapperObj.EnterText(driver,textBox2,practice),"Not able to Enter text in text Box 2");
        WebElement experience=driver.findElement(By.xpath("//div[@data-value='0 - 2']"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,experience), "Not bale to select Experience");
        WebElement CheckboxJava = driver.findElement(By.xpath("//div[@role='checkbox' and @data-answer-value='Java']"));
        WebElement CheckBoxSelenium = driver.findElement(By.xpath("//div[@role='checkbox' and @data-answer-value='Selenium']"));
        WebElement CheckBoxTestNG = driver.findElement(By.xpath("//div[@role='checkbox' and @data-answer-value='TestNG']"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,CheckboxJava), "Not able to select Java");
        Assert.assertTrue(wrapperObj.ClickElement(driver,CheckBoxSelenium), "Not able to select Selenium");
        Assert.assertTrue(wrapperObj.ClickElement(driver,CheckBoxTestNG), "Not able to select TestNG");
        WebElement Salutation = driver.findElement(By.xpath("//span[contains(text(),'Choose')]"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,Salutation), "Not able to open Salutation");
        Thread.sleep(3000);
        //WebElement salumrs=driver.findElement(By.xpath("//div[@role='option' and @data-value='Mrs']"));
        //Assert.assertTrue(wrapperObj.ClickElement(driver,salumrs), "Not able to select MRS");
        WebElement salumrs = driver.findElement(By.xpath("//div[@role='presentation']//div[@role='option' and @data-value='Mrs']"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,salumrs), "Not able to select MRS");
                //Assert.assertTrue(wrapperObj.selectDropDownElement(driver,Salutation,"Mrs"), "Not able to select TestNG");
        WebElement Date= driver.findElement(By.xpath("//input[@type='date']"));
        String dateText=wrapperObj.DatePicker(driver,7);
        Assert.assertTrue(wrapperObj.EnterText(driver,Date,dateText), "Not able to enter Date");
        String time[] = wrapperObj.TimePicker(driver);
        WebElement hour= driver.findElement(By.xpath("//input[@aria-label='Hour']"));
        WebElement minutes= driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        // WebElement am= driver.findElement(By.xpath("//div[@role='listbox']//div[@data-value='AM']"));
        // WebElement pm= driver.findElement(By.xpath("//div[@role='listbox']//div[@data-value='PM']"));
        Assert.assertTrue(wrapperObj.EnterText(driver,hour,"7"), "Not able to enter Hours");
        Assert.assertTrue(wrapperObj.EnterText(driver,minutes,"30"), "Not able to enter Minutes");
        // if(time[2].equalsIgnoreCase("AM")){
        //     Assert.assertTrue(wrapperObj.ClickElement(driver,am), "Not able to enter AM/PM");
        // }
        // else{
        //      Assert.assertTrue(wrapperObj.ClickElement(driver,pm), "Not able to enter AM/PM");
        // }
        WebElement submit=driver.findElement(By.xpath("//span[contains(text(),'Submit')]"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,submit), "Not able to Click Submit");
        WebElement Message=driver.findElement(By.xpath("//div[@role='heading']/following-sibling::div"));
        System.out.println(Message.getText());  
    
    }
    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}