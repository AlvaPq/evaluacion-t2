package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target EMAIL = Target.the("email input")
            .located(By.id("input-email"));

    public static final Target PASSWORD = Target.the("password input")
            .located(By.id("input-password"));

    public static final Target LOGIN_BUTTON = Target.the("login button")
            .located(By.xpath("//input[@value='Login']"));

    public static final Target ACCOUNT_NAME = Target.the("account name")
            .located(By.xpath("//div[@id='top-links']//a[contains(@href,'account/account')]"));

    public static final Target ERROR_MESSAGE = Target.the("error message")
            .located(By.xpath("//div[contains(@class,'alert-danger')]"));

    public static final Target ACCOUNT_TITLE = Target.the("account title")
            .locatedBy("//h2[text()='My Account']");
}