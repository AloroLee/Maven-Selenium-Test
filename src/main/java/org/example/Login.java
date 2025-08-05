package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.List;

public class Login {
//Stored in a reference variable type
    public static void openUrl(String Url, WebDriver driver){
        driver.get(Url);
    }

    public static void main (String[] args){
        WebDriver driver = new ChromeDriver();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        openUrl("https://www.saucedemo.com/", driver);
//        By elementUsername = By.id("user-name");
//        driver.findElement(elementUsername).sendKeys("standard_user");


//        By elementPassword = By.id("password");
//        driver.findElement(elementPassword).sendKeys("secret_sauce");
//
//        By elementLogin = By.id("login-button");
//        driver.findElement(elementLogin).click();
//
//        By elementPassword = By.xpath("//input[@id='password']");
//        driver.findElement(elementPassword).sendKeys("secret_sauce");
//
//        By elementLogin = By.xpath("//input[@id='login-button']");
//        driver.findElement(elementLogin).click();

        By userNameLocator = By.tagName("input");
        List<WebElement> elementList = driver.findElements(userNameLocator);
        elementList.get(0).sendKeys("standard_user");
        elementList.get(1).sendKeys("secret_sauce");
        elementList.get(2).click();

        By bagLocator = By.xpath("//img[@class='inventory_item_img']");
        driver.findElement(bagLocator);

        By addCart = By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']");
        driver.findElement(addCart).click();

        By menuButton = By.xpath("//button[@id='react-burger-menu-btn']");
        driver.findElement(menuButton).click();

        //LinkText
        By logoutButton = By.linkText("Logout");
        driver.findElement(logoutButton).click();

//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
//        wait.until(ExpectedConditions.textToBe(By.id("login-button"), "signup"));
//        driver.findElement(By.id("login-button")).click();

        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class)
                .ignoring(ElementNotInteractableException.class)
                            .withMessage("Element not found");

        wait.until(ExpectedConditions.presenceOfElementLocated(userNameLocator)).sendKeys("user-name");

//        By cssSelectorUsername = By.cssSelector("tagname[id='value']");
//        By cssSelectorUsernae = By.cssSelector("#value"); for id
//        By cssSelectorPassword = By.cssSelector("tagname[.class='value']");
//        By cssSelectorlog = By.cssSelector("tagname[#id='value']");




//        By partialLinkText = By.partialLinkText("log");
//        driver.findElement(partialLinkText).click();

    }


//Identify the element
//Perform action

//    Locators
//    id
//    name
//    cssSelectors
//    id# (specific) and class . (list) and tagName
//    partial search ^start,$end,*anywhere
//    tagName
//    Xpath --> TAG NAME AND ID ATTRIBUTES
//      <p id="myParagraph">This is my paragraph.</p>
//      //p[@id='myParagraph'] (Relative Xpath)
//    linkText
//    className
//    Partial Link Text


//Why Wait
//  Implicit wait (globally wait)
//      Tell the Webdriver to wait a certain amount of time before throwing an NoSuchElementExceptions
//        driver.manage().timeouts().implicitlyWait(durations.ofseconds(10))

//Explicit wait
//  Wait for a certain condition to occur before proceeding further
//    condition and time to throw an error
//    WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(7));
//    wait.until(ExpectedConditions.textToBe), "signup"));
//    driver.findElement(By.id("login-button")).click();

//Fluent wait
//Is an advanced form of implicit wait (more control over the wait time)
//  polling interval, ignoring exceptions and custom error messages




    //To driver open a web page but need to change elements
//    public static void main (String[] args){
//        ChromeDriver driver = new ChromeDriver();
//        driver.get("https://www.google.com");
//    }
}
