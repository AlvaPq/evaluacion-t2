package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {

    public static final Target SEARCH_INPUT = Target.the("search input")
            .located(By.name("search"));

    public static final Target SEARCH_BUTTON = Target.the("search button")
            .located(By.cssSelector("button.btn.btn-default.btn-lg"));


    public static Target ADD_TO_CART_BUTTON(String producto) {
        return Target.the("add to cart button for " + producto)
                .locatedBy("//a[text()='" + producto + "']/ancestor::div[@class='product-thumb']//button[contains(@onclick,'cart.add')]");
    }

    public static final Target CART_TOTAL = Target.the("cart total")
            .located(By.id("cart-total"));

    public static final Target VIEW_CART_BUTTON = Target.the("view cart button")
            .located(By.xpath("//strong[contains(text(),'View Cart')]"));

    public static final Target PRODUCT_NAME_CART = Target.the("product name in cart")
            .located(By.cssSelector(".table-responsive tbody tr td:nth-child(2) a"));
}