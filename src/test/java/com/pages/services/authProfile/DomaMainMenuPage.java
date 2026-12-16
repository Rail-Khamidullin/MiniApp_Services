package com.pages.services.authProfile;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.pages.BasePage;
import io.qameta.allure.Step;

public class DomaMainMenuPage extends BasePage {

    // Локаторы (инициализируем в конструкторе)
    private final Locator chooseAddress;                       // кнопка для выбора адреса
    private final Locator needAddress;                         // требуемый адрес

    public DomaMainMenuPage(Page page) {
        super(page);
        this.chooseAddress = page.locator("[id='resident-selector']");
        this.needAddress = nameLocator("г Москва, ул Поклонная, д 3, кв 109");
    }

    @Override
    @Step("Проверка отображение объектов главного окна приложения Doma")
    public boolean isPageLoaded(int timeout) {
        String locatorName = "Пусто";
        // Ждем появления кнопок (с таймаутом 10 секунд)
        try {
            locatorName = "chooseAddress";
            chooseAddress.waitFor(new Locator.WaitForOptions().setTimeout(timeout));

            return true; // если исключения не было, элемент найден
        } catch (Exception e) {
            System.out.println("Элемент не найден: " + locatorName);
            // скриншот, в случае падения теста
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(screenshotPath(DomaMainMenuPage.class, "error")));
            return false; // элемент не найден
        }
    }

    @Step("Отобразить страницу под конкретного пользователя и адрес")
    public MainMenuForAddressPage displayingMenuAtAddress() {
        chooseAddress();
        return new MainMenuForAddressPage(page);
    }

    // Выбрать ОН пользователя
    private void chooseAddress() {
        chooseAddress.click();
        needAddress.click();
    }
}
