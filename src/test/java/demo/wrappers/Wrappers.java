package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
//import java.util.concurrent.TimeoutException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.sql.Date;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public Boolean WaitforVisibility(WebDriver driver,WebElement element){
        try{
             WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
             wait.until(ExpectedConditions.visibilityOf(element));
             return true;
        }
       catch(TimeoutException e){
        return false;
       }


    }



    public Boolean OpenForm(WebDriver driver, String url) throws InterruptedException{
                
        driver.get(url);
        Thread.sleep(1000);
        WebElement title=driver.findElement(By.xpath("//div[@role='heading']//span[contains(text(),'QA Assignment - Automate Google Forms')]"));
        return WaitforVisibility(driver, title);
    }
       

    public Boolean EnterText(WebDriver driver, WebElement element,String text) {      
            Boolean Status = WaitforVisibility(driver, element);
    
            if(element.isEnabled()){
                element.sendKeys(text);            
                return true;
            }else{
                return false;
            }   
        }       
       
    

    public Boolean ClickElement(WebDriver driver, WebElement element){
        if(WaitforVisibility(driver,element)){
            if(element.isEnabled()){
                element.click();
            return true;
            }            
        }
            return false;
        }
    

    public Boolean selectDropDownElement(WebDriver driver, WebElement element, String value){
        if(WaitforVisibility(driver,element)){
            Select select = new Select(element);
            select.selectByValue(value);
            if(element.isSelected())
                return true;
        }
    
            return false;
        
    }   

    public String DatePicker(WebDriver driver,int numberOfDays){
        LocalDate currentDate= LocalDate.now();
        String date=currentDate.minusDays(numberOfDays).format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        return date;
    }

     public String[] TimePicker(WebDriver driver){
        int hour,minutes;
        String ampm;       
        LocalTime currentTime=LocalTime.now();
        if(currentTime.getHour() >12 ){
            hour=currentTime.getHour()-12;
            ampm="PM";
            minutes=currentTime.getMinute();
        }
        else if(currentTime.getHour() <12 ){
            hour=currentTime.getHour();
            ampm="AM";
            minutes=currentTime.getMinute();
        }
        else{
            hour=12;
            ampm="AM";
            minutes=currentTime.getMinute();
        }
         String[] time={String.valueOf(hour),String.valueOf(minutes),ampm};
        return time;
        
     }

     public String getEpochTime(){
        long epoch = System.currentTimeMillis()/1000;
        String date = new java.text.SimpleDateFormat("MM/dd/yyyy HH:mm:ss").format(new java.util.Date (epoch*1000));
        return date;
     }
    }

   

