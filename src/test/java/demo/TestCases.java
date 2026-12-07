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
    public void testCase01() throws InterruptedException{
        //Opening Form
        String formLink= "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform";
        Assert.assertTrue(wrapperObj.OpenForm(driver,formLink),"Form not opened as expected");
        //Entering Name
        WebElement name=driver.findElement(By.xpath("//div[@id='i1']/following::input[1]"));
        Assert.assertTrue(wrapperObj.EnterText(driver,name,"Crio Learner"), "Not able to Enter Name");
        System.out.println(name.getText());

        //Entering why Practice Automation
        WebElement textBox2 = driver.findElement(By.xpath("//div[@class='Pc9Gce Wic03c']/child::textarea"));
        String practice= "I want to be the best QA Engineer!" + wrapperObj.getEpochTime();
        Assert.assertTrue(wrapperObj.EnterText(driver,textBox2,practice),"Not able to Enter text in text Box 2");
        System.out.println(textBox2.getText());

        //Entering YOE
        WebElement yoe = driver.findElement(By.xpath("//div[@data-value='0 - 2']"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,yoe), "Not able to select YOE");




        //Entering Skillset
        WebElement CheckboxJava = driver.findElement(By.xpath("//div[@role='checkbox' and @data-answer-value='Java']"));
        WebElement CheckBoxSelenium = driver.findElement(By.xpath("//div[@role='checkbox' and @data-answer-value='Selenium']"));
        WebElement CheckBoxTestNG = driver.findElement(By.xpath("//div[@role='checkbox' and @data-answer-value='TestNG']"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,CheckboxJava), "Not able to select Java");
        Assert.assertTrue(wrapperObj.ClickElement(driver,CheckBoxSelenium), "Not able to select Selenium");
        Assert.assertTrue(wrapperObj.ClickElement(driver,CheckBoxTestNG), "Not able to select TestNG");


        //Selecting Salutation
        WebElement Salutation = driver.findElement(By.xpath("//span[contains(text(),'Choose')]"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,Salutation), "Not able to open Salutation");
        Thread.sleep(3000);       
        WebElement salumrs = driver.findElement(By.xpath("//div[@role='presentation']//div[@role='option' and @data-value='Mrs']"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,salumrs), "Not able to select MRS");       

        //Entering Date
        WebElement Date= driver.findElement(By.xpath("//input[@type='date']"));
        String dateText=wrapperObj.DatePicker(driver,7);
        Assert.assertTrue(wrapperObj.EnterText(driver,Date,dateText), "Not able to enter Date");

        //Entering Time
        String time[] = wrapperObj.TimePicker(driver);
        WebElement hour= driver.findElement(By.xpath("//input[@aria-label='Hour']"));
        WebElement minutes= driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        //WebElement ampmDropdown = driver.findElement(By.xpath("//div[@role='listbox' and @aria-label='AM or PM']"));        
        Assert.assertTrue(wrapperObj.EnterText(driver,hour,"07"), "Not able to enter Hours");
        Assert.assertTrue(wrapperObj.EnterText(driver,minutes,"30"), "Not able to enter Minutes");   
        //Assert.assertTrue(wrapperObj.ClickElement(driver,ampmDropdown), "Not able to Open the DropDown"); 
        //Thread.sleep(3000);  
        //WebElement am= driver.findElement(By.xpath("//div[@data-value='AM']"));
        //Assert.assertTrue(wrapperObj.ClickElement(driver,am), "Not able to select AM");  
        
        //Submitting
        WebElement submit=driver.findElement(By.xpath("//span[contains(text(),'Submit')]"));
        Assert.assertTrue(wrapperObj.ClickElement(driver,submit), "Not able to Click Submit");

        //Validating Submission

        Thread.sleep(3000);
        WebElement Message=driver.findElement(By.xpath("//div[@role='heading']/following-sibling::div"));
        String thanksText=Message.getText();
        System.out.println(Message.getText());  
        Assert.assertTrue(thanksText.contains("Thanks for your response"),"Form Submission not successful");
        System.out.println(Message.getText());  
        
    }
    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}