package com.pages.services.serviceBooking;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.pages.BasePage;
import io.qameta.allure.Step;
import java.nio.file.Paths;
import static com.data.TextServices.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.utils.BasePageFactory.openPage;

public class HalfFootballPage extends BasePage {

    // Локаторы (инициализируем в конструкторе)
    private final Locator onMainButton;                        // кнопка "На главную"
    private final Locator buttonBack;                          // кнопка "Назад"
    private final Locator mainHeader;                          // главный заголовок "Бронирование 1/2 футбольного поля"
    private final Locator header;                              // заголовок "Об услуге"
    private final Locator buttonFurther;                       // кнопка "Далее"
    private final Locator halfFootballField;                   // кнопка "Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)"
    private final Locator disclaimerBlock;                     // дисклеймер снизу
    private final Locator descriptionBlock;                    // блок с описанием услуги
    private final Locator priceBlock;                          // блок с ценой


    public HalfFootballPage(Page page) {
        super(page);
        this.onMainButton = nameLocator("На главную");
        this.buttonBack = page.locator("//div[contains(@id, 'header')]//button[contains(@class, 'MuiIconButton-root')]");
        this.mainHeader = nameLocator("Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)");
        this.buttonFurther = nameLocator("Далее");
        this.header = nameLocator("Об услуге");
        this.descriptionBlock = page.locator("//div[contains(@class, 'MuiBox-root')]//div[@class='css-sdsg2e']");
        this.disclaimerBlock = page.locator("//div[contains(@class, 'MuiBox-root')]/p[contains(@class, 'MuiTypography-body2')]");
        this.halfFootballField = nameLocator("Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)");
        this.priceBlock = page.locator("//div[contains(@class, 'MuiBox-root')]//div[contains(@class, 'MuiStack-root')]");
    }

    @Override
    @Step("Проверка отображения объектов окна 'Бронирование общественных и спортивных пространств'")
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
            locatorName = "header";
            header.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "disclaimerBlock";
            disclaimerBlock.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "descriptionBlock";
            descriptionBlock.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "halfFootballField";
            halfFootballField.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "priceBlock";
            priceBlock.waitFor(new Locator.WaitForOptions().setTimeout(timeout));

            return true; // если исключения не было, элемент найден
        } catch (Exception e) {
            System.out.println("Элемент не найден: " + locatorName);
            // скриншот, в случае падения теста
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshots/BookingPage/HalfFootballPage/isPageLoaded_error.png")));
            return false; // элемент не найден за 10 секунд
        }
    }

    @Step("Проверка соответствия текста ФР и ОР")
    public boolean verifyContent() {
        try {
            // проверяем каждый элемент
            assertThat(priceBlock).containsText("Полная предоплата");
            assertThat(descriptionBlock).containsText(DESCRIPTION_BOOKING_HALF_FOOTBALL_FIELD);
            return true;
        } catch (Exception e) {
            System.out.println("Ошибка при проверке контента: " + e.getMessage());
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get("screenshots/HalfFootballPage/verifyContent.png")));
            return false;
        }
    }

    // открыть страницу Бронирование 1/2 футбольного поля
    public BookingHalfFootballPage tapToBookingHalfFootballPage() {
        halfFootballField.click();
        return openPage(buttonFurther, page, BookingHalfFootballPage.class);
    }
}
