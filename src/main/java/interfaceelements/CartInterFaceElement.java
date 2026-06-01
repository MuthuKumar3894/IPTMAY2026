package interfaceelements;

public interface CartInterFaceElement {
    String addcart_xpath = "//a[text() = 'Cart']";
    String button_xpath = "//button[@data-target = '#orderModal']";
    String name_xpath = "//input[@id='name']";
    String country_xpath = "//input[@id='country']";
    String city_xpath = "//input[@id='city']";
    String card_xpath = "//input[@id='card']";
    String month_xpath = "//input[@id='month']";
    String year_xpath = "//input[@id='year']";
    String purchase_xpath = "//button[text() = 'Purchase']";
}
