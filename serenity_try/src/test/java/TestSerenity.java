import net.serenitybdd.junit.runners.SerenityRunner;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;
import steps.StepsForSerenity;

@RunWith(SerenityRunner.class)
public class TestSerenity {

    @Managed(driver = "chrome")
    WebDriver driver;

    @Steps
    StepsForSerenity steps;

    @Test
    public void verifyTwoChosenProductsAreCompared() {


        String siteHomePage = "https://pn.com.ua/ct/1044/";

        steps.a_user_visits_a_page(siteHomePage);

        steps.the_user_chooses_two_products_to_compare();
        steps.the_user_compares_two_products();

        String a = "Kingston NV3 1 TB (SNV3S/1000G)";
        String b = "Samsung 990 Evo Plus 1 TB (MZ-V9S1T0BW)";
        steps.the_user_can_see_two_products_are_compared(a, b);
    }
}
