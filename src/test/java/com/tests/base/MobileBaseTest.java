package com.tests.base;

import com.config.Configuration;
import com.cookies.CookiesManager;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import java.io.IOException;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MobileBaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    public static String TOKEN;

    private static final Configuration CONFIG = new Configuration();

    @BeforeAll
    public void beforeAll() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false));

        // закомиченный метод, потому что нет доступа для получения токена !!!
//        TOKEN = TokenAuthorization.getToken();
    }

    @BeforeEach
    public void setUp() throws IOException {
        context = browser.newContext(new Browser.NewContextOptions()
                .setUserAgent("Mozilla/5.0 (iPhone; CPU iPhone OS 17_0 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.0 Mobile/15E148 Safari/604.1")
                .setViewportSize(768, 1024)
                .setDeviceScaleFactor(3)
                .setHasTouch(true)
                .setIsMobile(true)
                .setLocale("ru-RU")
                .setTimezoneId("Europe/Moscow")
        );

        // 1. Сначала добавляем cookies в контекст
        CookiesManager.load(context);

        // 2. Только потом открываем страницу
        page = context.newPage();
        page.navigate(getBaseUrl());

        // 3. Проверяем, что авторизация прошла
        assertAuthorized();
    }

    private void assertAuthorized() {
        // Подставьте реальный признак авторизации
        try {
            page.waitForSelector("[id='resident-selector']",
                    new Page.WaitForSelectorOptions().setTimeout(10_000));
        } catch (PlaywrightException e) {
            throw new IllegalStateException(
                    "❌ Авторизация не прошла — cookies устарели. " +
                            "Запустите: mvn test -Dtest=AuthBootstrapTest");
        }
    }

    private static String getBaseUrl() {
        return CONFIG.getProperty("base.url", "https://m.d.doma.ai/");
    }

    @AfterEach
    public void tearDown() {
        if (page != null) page.close();
        if (context != null) context.close();
    }

    @AfterAll
    public void afterAll() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
