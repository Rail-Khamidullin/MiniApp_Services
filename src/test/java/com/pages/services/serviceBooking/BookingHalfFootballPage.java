package com.pages.services.serviceBooking;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.pages.BasePage;
import com.pages.services.electricalWork.RegistrationApplicationPage;
import com.pages.services.electricalWork.SupportRegistrationPage;
import com.pages.services.electricalWork.WindowRegistrationCompletedPage;
import com.pages.services.enums.BonusOption;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.file.Paths;
import static com.utils.BasePageFactory.openPage;

// окно выбор даты  для брони поля
public class BookingHalfFootballPage extends BasePage {

    // логирование
    private static final Logger logger = LoggerFactory.getLogger(BookingHalfFootballPage.class);

    // локаторы (инициализируем в конструкторе)
    private final Locator onMainButton;                  // кнопка "На главную"
    private final Locator buttonBack;                    // кнопка "Назад"
    private final Locator mainHeader;                    // главный заголовок "Бронирование 1/2 футбольного поля)"
    private final Locator header;                        // заголовок "Оформление заявки"
    private final Locator sendRequestButton;             // кнопка "Отправить заявку"
    private final Locator dataField;                     // поле с выбором даты выпол. заявки
    private final Locator timeField;                     // поле с выбором времени заявки
    private final Locator setNewMonth;                   // кнопка выбора следующего месяца
    private final Locator okButton;                      // кнопка подтверждения
    private final Locator cancelButton;                  // отмена выбора
    private final Locator timeInterval;                  // выбор поля временного интервала
    private final Locator setTime;                       // установка временного интервала
    private final Locator cancelTime;                    // отмена выбранного времен. интервала
    private final Locator comments;                      // поле для заполнения комментария

    private SupportRegistrationPage supportRegistrationPage = new SupportRegistrationPage(page);
    public String textComment;                           // текст, который будет добавлен в поле комментарий
    public Double currentBonuses;                        // кол-во бонусов после оформления услуги

    public BookingHalfFootballPage(Page page) {
        super(page);
        this.onMainButton = nameLocator("На главную");
        this.buttonBack = page.locator("//div[contains(@id, 'header')]//button[contains(@class, 'MuiIconButton-root')]");
        this.mainHeader = nameLocator("Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)");
        this.header = nameLocator("Оформление заявки");
        this.sendRequestButton = nameLocator("Отправить заявку");
        this.dataField = page.locator("//div[contains(@class, 'MuiPickersInputBase-sectionsContainer')]");
        this.timeField = page.locator("//input[@class ='css-2qh9zc']");
        this.setNewMonth = page.locator("//div[contains(@class, 'MuiPickersArrowSwitcher-root')]//button[contains(@class, 'MuiPickersArrowSwitcher-nextIconButton')]");
        this.okButton = nameLocator("Ок");
        this.cancelButton = nameLocator("Отмена");
        this.timeInterval = page.locator("//div[@class ='mbsc-timegrid-row']//div[contains(text(), '09:00')]");
        this.setTime = nameLocator("Установить");
        this.cancelTime = nameLocator("Отмена");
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

    @Step("Оформление заявки")
    public WindowRegistrationCompletedPage registrationAndBonus(BonusOption bonusOption, String time) {
        setDate();                                                                    // устанавливаем дату
        supportRegistrationPage.setTimeInterval(timeField,
                time,
                setTime);                                                             // устанавливаем временной интервал в формате 09:30
        textComment = supportRegistrationPage.setTextInComment(comments.first());     // вводим комментарий
        return openPage(sendRequestButton,                                            // выбираем кнопку "Отправить заявку"
                page,
                WindowRegistrationCompletedPage.class);
    }

    @Step("Выбор даты")
    private void setDate() {
        dataField.click();                                                            // выбор поля с датой
        int setDay = supportRegistrationPage.setDay(setNewMonth);                     // получаем следующий день для выбора дня получения услуги
        page.locator("button[role='gridcell']:text-is('" + setDay + "'):not([disabled])").click();
        okButton.click();                                                             // принимаем дату
    }
}
