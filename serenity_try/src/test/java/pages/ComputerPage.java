package pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ComputerPage extends PageObject {

    @FindBy(xpath = ".//*[@id='column-center']/section/div/article/div/div")
    private WebElement ITService;

    public String getTextITService() {
        return ITService.getText();
    }
}

