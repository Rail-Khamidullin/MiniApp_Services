package com.pages.services.serviceBooking;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.pages.BasePage;
import com.pages.services.electricalWork.SupportRegistrationPage;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.file.Paths;
import static com.utils.BasePageFactory.openPage;

// окно выбора даты для брони поля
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

    private final Locator setTime;                       // установка временного интервала
    private final Locator cancelTime;                    // отмена выбранного времен. интервала
    private final Locator comments;                      // поле для заполнения комментария
    private final Locator nextButton;                    // кнопка "Далее"

    private SupportRegistrationPage supportRegistrationPage = new SupportRegistrationPage(page);
    public String textComment;                           // текст, который будет добавлен в поле комментарий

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
        this.setTime = nameLocator("Установить");
        this.cancelTime = nameLocator("Отмена");
        this.comments = page.locator("//label[text()='Комментарий']/following-sibling::div//textarea");
        this.nextButton = nameLocator("Далее");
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

    @Step("Выбор даты и временного слота")
    private void setDate() {
        dataField.click();                                                            // выбор поля с датой
        int setDay = supportRegistrationPage.setDay(setNewMonth);                     // получаем следующий день для выбора дня получения услуги
        page.locator("button[role='gridcell']:text-is('" + setDay + "'):not([disabled])").click();
        okButton.click();                                                             // принимаем дату
    }

    @Step("Выбор зоны бронирования")
    public ChoiseLocationPage returnTimeSlot() {
        String text = supportRegistrationPage.selectAnyFreeSlot();
        Locator interval = page.locator("//div[@class ='mbsc-timegrid-row']//div[contains(text(), '" + text + "')]");
        interval.click();
        return openPage(nextButton, page, ChoiseLocationPage.class);
    }
}
