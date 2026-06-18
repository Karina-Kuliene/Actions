package lt.techin.actions.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsPage extends BasePage{

    private static final By DRAGGABLE = By.cssSelector("#draggable");
    private static final By DROPPABLE = By.cssSelector("#droppable");
    private static final By DROPPABLE_COLOR = By.cssSelector("#droppable p");
    private static final By CLICK_ME = By.cssSelector("#double-click");
    private static final By HOVER_FIRST = By.xpath("//button[contains(normalize-space(),'Hover Over Me First!')]");
//    private static final By HOVER_SECOND = By.xpath("//button[contains(normalize-space(),'Hover Over Me Second!')]");
//    private static final By HOVER_THIRD = By.xpath("//button[contains(normalize-space(),'Hover Over Me Third!')]");

    public ActionsPage(WebDriver driver) {
        super(driver);
    }

    public void dragAndDropAction(){
        Actions actions = new Actions(driver);
        WebElement draggable = driver.findElement(DRAGGABLE);
        WebElement droppable = driver.findElement(DROPPABLE);
        actions.dragAndDrop(draggable, droppable).build().perform();
    }

    public String getColor(){
        WebElement droppable = driver.findElement(DROPPABLE_COLOR);
        return droppable.getCssValue("background-color");
    }

    public void doubleClickItem(){
        Actions actions = new Actions(driver);
        WebElement clickMe = driver.findElement(CLICK_ME);
        actions.doubleClick(clickMe).build().perform();
    }

    public String getClickMeClass() {
        WebElement clickMeClass = driver.findElement(CLICK_ME);
        return clickMeClass.getAttribute("class");
    }

    public void hoverOverMe(){
        Actions actions = new Actions(driver);
        WebElement hoverOverMeFirst = driver.findElement(HOVER_FIRST);
//        WebElement hoverOverMeSecond = driver.findElement(HOVER_SECOND);
//        WebElement hoverOverMeThird = driver.findElement(HOVER_THIRD);
        actions.moveToElement(hoverOverMeFirst).build().perform();
        driver.findElement(By.cssSelector("div.dropdown > div.dropdown-content > a.list-alert")).click();
    }

    public void clickAndHold(){
        Actions actions = new Actions(driver);
        WebElement clickAndHold = driver.findElement(By.cssSelector("#click-box"));
        actions.clickAndHold(clickAndHold).build().perform();
    }
}
