package com.pages.services.serviceBooking;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.pages.BasePage;
import com.pages.services.electricalWork.SupportRegistrationPage;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Paths;

public class ChoiseLocationPage extends BasePage {

    // логирование
    private static final Logger logger = LoggerFactory.getLogger(ChoiseLocationPage.class);

    // локаторы (инициализируем в конструкторе)
    private final Locator onMainButton;                  // кнопка "На главную"
    private final Locator buttonBack;                    // кнопка "Назад"
    private final Locator mainHeader;                    // главный заголовок "Выбор места"
    private final Locator header;                        // заголовок "Бронирование общественных и спортивных пространств > Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)"
    private final Locator nextButton;                    // кнопка "Далее"

    private final Locator comments;                      // поле для заполнения комментария

    private SupportRegistrationPage supportRegistrationPage = new SupportRegistrationPage(page);
    public String textComment;                           // текст, который будет добавлен в поле комментарий

    public ChoiseLocationPage(Page page) {
        super(page);
        this.onMainButton = nameLocator("На главную");
        this.buttonBack = page.locator("//div[contains(@id, 'header')]//button[contains(@class, 'MuiIconButton-root')]");
        this.mainHeader = nameLocator("Выбор места");
        this.header = nameLocator("Бронирование общественных и спортивных пространств > Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)");
        this.nextButton = nameLocator("Далее");

        this.comments = page.locator("//label[text()='Комментарий']/following-sibling::div//textarea");
    }

    @Override
    @Step("Проверка отображение объектов окна 'Услуги'")
    public boolean isPageLoaded(int timeout) {
        String locatorName = "Пусто";
        // Ждем появления кнопок (с таймаутом 10 секунд)
        try {
            locatorName = "onMainButton";
            onMainButton.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "buttonBack";
            buttonBack.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "mainHeader";
            mainHeader.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "header";
            header.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "comments";
            comments.first().waitFor(new Locator.WaitForOptions().setTimeout(timeout));

            return true;              // если исключения не было, элемент найден
        } catch (Exception e) {
            logger.error("Элемент не найден: {}", locatorName);
            // скриншот, в случае падения теста
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshots/BookingPage/HalfFootballPage/BookingHalfFootballPage/isPageLoaded.png")));
            return false;             // элемент не найден за 10 секунд
        }
    }

    // энам для выбора части поля
    public enum Place {
        LEFT("Левое"),
        RIGHT("Правое");

        private final String label;

        Place(String label) {
            this.label = label;
        }

        public String label() {
            return label;
        }
    }

    // метод для выбора одной части футбольного поля
    public void selectPlace(Place place) {
        Locator locator = page.locator(
                "rect[role='button'][aria-label*='" + place.label() + "']']"
        );
//        locator.scrollIntoViewIfNeeded();
        locator.click();
    }
}
