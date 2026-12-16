package com.pages.services.authProfile;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.pages.BasePage;
import io.qameta.allure.Step;
import java.nio.file.Paths;

public class MainMenuForAddressPage extends BasePage {

    // Локаторы (инициализируем в конструкторе)
    private final Locator header;                       // краткий адрес пользователя
    private final Locator needAddress;                  // требуемый адрес
    private final Locator appService;                   // МиниАпп "Услуги"
    private final Locator appSettlement;                // МиниАпп "Заселение"

    public MainMenuForAddressPage(Page page) {
        super(page);
        this.header = nameLocator("Квартира 109");
        this.needAddress = page.locator("#selected-address:has-text('г Москва, ул Поклонная, д 3, кв 109')");
        this.appService = nameLocator("УСЛУГИ");
        this.appSettlement = nameLocator("ЗАСЕЛЕНИЕ");
    }

    @Override
    @Step("Проверка отображение объектов главного окна приложения Doma")
    public boolean isPageLoaded(int timeout) {
        String locatorName = "Пусто";
        try {
            locatorName = "header";
            header.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "needAddress";
            needAddress.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "appService";
            appService.waitFor(new Locator.WaitForOptions().setTimeout(timeout));
            locatorName = "appSettlement";
            appSettlement.waitFor(new Locator.WaitForOptions().setTimeout(timeout));

            return true; // если исключения не было, элемент найден
        } catch (Exception e) {
            System.out.println("Элемент не найден: " + locatorName);
            System.out.println("Причина: " + e.getMessage());
            // скриншот, в случае падения теста
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(screenshotPath(MainMenuForAddressPage.class, "error")));
            return false; // элемент не найден
        }
    }
}
