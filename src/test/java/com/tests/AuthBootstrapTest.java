package com.tests;

import com.cookies.CookiesManager;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;

// Тест, при котором требуется вручную авторизоваться для получения куки
public class AuthBootstrapTest {

    @Test
    public void saveCookiesAfterManualLogin() throws Exception {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context = browser.newContext(
                    new Browser.NewContextOptions()
                            .setUserAgent("Mozilla/5.0 (iPhone; CPU iPhone OS 17_0 like Mac OS X) " +
                                    "AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.0 Mobile/15E148 Safari/604.1")
                            .setViewportSize(768, 1024)
                            .setDeviceScaleFactor(3)
                            .setHasTouch(true)
                            .setIsMobile(true)
                            .setLocale("ru-RU")
                            .setTimezoneId("Europe/Moscow")
            );

            Page page = context.newPage();
            page.navigate("https://m.d.doma.ai/");

            System.out.println("👉 Войдите вручную по SMS в открытом окне браузера.");
            System.out.println("👉 Тест продолжит работу, когда вы окажетесь на главной странице Doma.");

            // Ждём авторизации
            page.waitForSelector("[id='resident-selector']",
                    new Page.WaitForSelectorOptions().setTimeout(600_000)); // 10 минут

            // Небольшая пауза, чтобы успели проставиться все cookies после редиректов
            page.waitForTimeout(3000);

            CookiesManager.save(context);

            browser.close();
        }
    }
}
