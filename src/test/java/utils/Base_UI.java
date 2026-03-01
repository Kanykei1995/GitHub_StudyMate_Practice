package utils;

import java.sql.Driver;
import java.time.Duration;
import java.util.Random;

public class Base_UI {

    // click on something we creating wait for element to be clickable
    public void waitAndClick(WebElement element){
        waitUntilClickable(20, element);
        element.click();


    }

    // this will wait for element to be visible
    // then it clears existing value and sent new keys(values)
    public void clearAndSendKeys(WebElement element, String keys){
        waitUntilVisable(20, element);
        element.clear();
        element.sendKeys(keys);

    }

    //click using Java Script method
    public void jsClick(WebElement element){
        waitUntilClickable(20, element);
        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
        js.executeScript("arguments[0].click();", element);
    }

    public void jsSendKeys(WebElement element, String value){
        waitUntilVisable(20, element);
        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
        js.executeScript("arguments[0].value='';", element);
        js.executeScript("arguments[0].value=arguments[1];", element, value);
    }

    public void sendKeys(WebElement element, String keys){
        waitUntilVisable(20, element);
        element.sendKeys(keys);
    }


    public WebDriverWait explicitWait(int seconds){
        return new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(seconds));
    }

    public void waitUntilClickable(int seconds, WebElement element){
        new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(seconds))
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitUntilVisable(int seconds, WebElement element){
        new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOf(element));
    }

    public void selectRandomOptionFromDropdown(WebElement dropdown, By optionsLocator){
        waitAndClick(dropdown);
        explicitWait(20).until(ExpectedConditions.numberOfElementsToBeMoreThan(optionsLocator, 1));
        //job title has 30 titles, this below starts from index 0 and end of jobtitles size
        int randomIndex = new Random().nextInt(0, Driver.getDriver().findElements(optionsLocator).size());
        // randomly clicks
        waitAndClick(Driver.getDriver().findElements(optionsLocator).get(randomIndex));

    }



}
