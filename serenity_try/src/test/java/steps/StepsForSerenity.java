package steps;

import net.thucydides.core.annotations.Step;
import pages.HomePage;
import pages.ComparePage;
import org.openqa.selenium.By;
import static org.assertj.core.api.Assertions.assertThat;
public class StepsForSerenity {

    // ТЕСТ №3 з ЛР6
    HomePage homePage;
    ComparePage comparePage;

    @Step("Пользователь открывает страницу {0}")
    public void a_user_visits_a_page(String url) {
        homePage.getDriver().get(url);
    }

    @Step("Пользователь выбирает два товара для сравнения")
    public void the_user_chooses_two_products_to_compare() {
        homePage.waitFor(3).seconds();

        homePage.find(By.xpath("//*[@id='column-center']/section/div[3]/article[1]/div[2]/div[3]/span[2]/a")).click();
        homePage.waitFor(1).seconds();

        homePage.find(By.xpath("//*[@id='column-center']/section/div[3]/article[2]/div[2]/div[3]/span[2]/a")).click();
        homePage.waitFor(1).seconds();
    }

    @Step("Пользователь сравнивает два товара")
    public void the_user_compares_two_products() {
        homePage.find(By.xpath("//*[@id='column-center']/section/div[1]/div[1]/a")).click();
        homePage.waitFor(3).seconds();
    }

    @Step("Пользователь видит 2 товара, которые сравниваются {0}")
    public void the_user_can_see_two_products_are_compared(String Product1, String Product2) {
        assertThat(comparePage.getTextProduct1()).contains(Product1);
        assertThat(comparePage.getTextProduct2()).contains(Product2);
    }
}

