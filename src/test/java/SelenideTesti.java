/*import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLOutput;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class SelenideTesti {

    @BeforeClass

    public void setup() {

        Configuration.browser = "chrome";
        Configuration.headless = false;
        Configuration.timeout = 1000;
        Configuration.holdBrowserOpen = true;
        Configuration.browserSize = "1920x1080";
    }

    @Test

    public void clickMe() {
        open("https://demoqa.com/elements");
        $(By.id("item-4")).click();

        SelenideElement target = $$("button.btn.btn-primary").last();
        target.scrollIntoView(true);
        executeJavaScript("arguments[0].click();", target);

        $("#dynamicClickMessage").should(exist).shouldHave(text("You have done a dynamic click"));

    }

    @Test

    public void addRecord(){

        open("https://demoqa.com/webtables");

        $("#addNewRecordButton").click();

        $("#firstName").type("Büşra");

        $("#lastName").type("Kazancioglu");

        $("#userEmail").type("bk@gmail.com");

        $("#age").type("33");

        $("#salary").type("1000");

        $("#department").type("QA");

        $("#submit").click();

        SelenideElement editRecord = $$("span[id^='edit-record']").last();
        editRecord.scrollIntoView(true);
        executeJavaScript("arguments[0].click();", editRecord);

        $("#userEmail").type("bbkazancioglu@gmail.com");
        $("#submit").click();

        ElementsCollection rows = $$(".ReactTable .rt-tbody .rt-tr-group");
        rows.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(4));
        System.out.println(rows.size());

        SelenideElement lastRow = rows.get(3);
        lastRow.getText();

        ElementsCollection cell = $$(".rt-td");

        SelenideElement lastcell = cell.get(3);
        String text = lastcell.getText();
        System.out.println("email:" +text);
        Assert.assertEquals(text, "bbkazancioglu@gmail.com");

    }

@AfterClass

    void quit();

}

 */

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class SelenideTesti {

    @BeforeClass
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.headless = false;
        Configuration.timeout = 5000;
        Configuration.holdBrowserOpen = true;
        Configuration.browserSize = "1920x1080";
    }
    @Test

    public void clickMe() {
        open("https://demoqa.com/elements");
        $(By.id("item-4")).click();

        SelenideElement target = $$("button.btn.btn-primary").last();
        target.scrollIntoView(true);
        executeJavaScript("arguments[0].click();", target);

        $("#dynamicClickMessage").should(exist).shouldHave(text("You have done a dynamic click"));

    }


    @Test
    public void addRecord() {

        open("https://demoqa.com/webtables");

        $("#addNewRecordButton").click();

        $("#firstName").type("Büşra");
        $("#lastName").type("Kazancioglu");
        $("#userEmail").type("bk@gmail.com");
        $("#age").type("33");
        $("#salary").type("1000");
        $("#department").type("QA");
        $("#submit").click();


        $("[id^='edit-record']").click();

        $("#userEmail").clear();
        $("#userEmail").type("bbkazancioglu@gmail.com");
        $("#submit").click();

        ElementsCollection rows = $$("div.rt-tbody div.rt-tr-group");
        rows.shouldBe(CollectionCondition.sizeGreaterThan(0)); // DOM’a düşene kadar bekler
        rows.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(4)); // 4’e ulaşana kadar bekler

        System.out.println("Toplam satır: " + rows.size());

        String fourthRowText = rows.get(3).getText();
        System.out.println("4. satır içeriği: " + fourthRowText);

        ElementsCollection cells = $$("div[role='gridcell']");
        cells.shouldBe(CollectionCondition.sizeGreaterThan(0));

        System.out.println("Toplam hücre: " + cells.size());

        if (cells.size() <= 3) {
            System.out.println("⚠ 3. index yok, Data henüz oluşmamış olabilir!");
            Assert.fail("Hücre sayısı 4'ten az: " + cells.size());
        }

        String emailText = cells.get(3).getText();
        System.out.println("email: " + emailText);

        Assert.assertEquals(emailText, "bbkazancioglu@gmail.com");
    }

    @AfterClass
    public void tearDown() {
        System.out.println("Testler bitti, browser kapatılıyor...");
        closeWebDriver();
    }
}