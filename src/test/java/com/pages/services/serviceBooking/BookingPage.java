package com.pages.services.serviceBooking;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.pages.BasePage;
import com.pages.services.electricalWork.LampInstallationPage;
import io.qameta.allure.Step;

import java.nio.file.Paths;

import static com.utils.BasePageFactory.openPage;

// окно "Бронирование общественных и спортивных пространств"
public class BookingPage extends BasePage {

    // Локаторы (инициализируем в конструкторе)
    private final Locator onMainButton;                             // кнопка "На главную"
    private final Locator buttonBack;                               // кнопка "Назад"
    private final Locator mainHeader;                               // главный заголовок "Бронирование общественных и спортивных пространств"
    private final Locator buttonFurther;                            // кнопка "Далее"
    private final Locator halfFootballField;                        // кнопка "Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)"

    public BookingPage(Page page) {
        super(page);
        this.onMainButton = nameLocator("На главную");
        this.buttonBack = page.locator("//div[contains(@id, 'header')]//button[contains(@class, 'MuiIconButton-root')]");
        this.mainHeader = nameLocator("Бронирование общественных и спортивных пространств");
        this.buttonFurther = nameLocator("Далее");
        this.halfFootballField = nameLocator("Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)");
    }

    @Override
    @Step("Проверка отображение объектов окна 'Бронирование общественных и спортивных пространств'")
    public boolean isPageLoaded(int timeout) {
        String locatorName = "Пусто";
        // Ждем появления кнопок (с таймаутом 10 секунд)
        try {
            locatorName = "onMainButton";
            onMainButton.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "buttonBack";
            buttonBack.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "buttonFurther";
            buttonFurther.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "mainHeader";
            mainHeader.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "halfFootballField";
            halfFootballField.waitFor(new Locator.WaitForOptions().setTimeout(timeout));

            return true; // если исключения не было, элемент найден
        } catch (Exception e) {
            System.out.println("Элемент не найден: " + locatorName);
            // скриншот, в случае падения теста
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshots/BookingPage/isPageLoaded_error.png")));
            return false; // элемент не найден за 10 секунд
        }
    }

    // открыть страницу Бронирование 1/2 футбольного поля
    public HalfFootballPage tapToHalfFootballPage() {
        halfFootballField.click();
        return openPage(buttonFurther, page, HalfFootballPage.class);
    }
}
