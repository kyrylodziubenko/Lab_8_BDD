package pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ComparePage extends PageObject {

    @FindBy(xpath = "//table/thead/tr/th[2]/div[2]/div[1]/a")
    private WebElement product1;

    @FindBy(xpath = "//table/thead/tr/th[3]/div[2]/div[1]/a")
    private WebElement product2;

    public String getTextProduct1() {
        waitFor(product1);
        return product1.getText();
    }

    public String getTextProduct2() {
        waitFor(product2);
        return product2.getText();
    }
}