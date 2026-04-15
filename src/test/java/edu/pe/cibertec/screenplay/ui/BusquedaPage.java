package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BusquedaPage {

    public static final Target SEARCH_INPUT = Target.the("search input")
            .located(By.name("search"));

    public static final Target SEARCH_BUTTON = Target.the("search button")
            .located(By.cssSelector("button.btn.btn-default.btn-lg"));

    public static final Target PRODUCT_RESULTS = Target.the("product results")
            .located(By.cssSelector(".product-thumb h4 a"));


    public static final Target NO_RESULTS_MESSAGE = Target.the("no results message")
            .located(By.xpath("//div[@id='content']//p[contains(text(),'There is no product')]"));
}