package lt.techin.actions;

import lt.techin.actions.pages.ActionsPage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ActionsTest extends BaseTest{

    @Test
    void dragAndDropTest (){
        ActionsPage actionsPage = new ActionsPage(driver);
        actionsPage.dragAndDropAction();
        String color = actionsPage.getColor();

//        assertEquals("rgba(244, 89, 80, 1)", color);
        assertThat(color).contains("244, 89, 80");
    }

    @Test
    void doubleClickTest (){
        ActionsPage actionsPage = new ActionsPage(driver);
        actionsPage.doubleClickItem();
        String classValue = actionsPage.getClickMeClass();

        assertThat(classValue).contains("div-double-click double");

    }

    @Test
    void hoverTest(){
        ActionsPage actionsPage = new ActionsPage(driver);
        actionsPage.hoverOverMe();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        assertNotNull(alert);

    }

    @Test
    void clickAndHoldTest(){
        ActionsPage actionsPage = new ActionsPage(driver);
        actionsPage.clickAndHold();

        assertEquals("Well done! keep holding that click now.....", driver.findElement(By.cssSelector("#click-box")).getText());
    }

}
