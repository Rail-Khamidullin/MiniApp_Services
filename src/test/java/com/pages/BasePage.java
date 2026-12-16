package com.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.nio.file.Path;
import java.nio.file.Paths;

// Базовый класс для всех страниц.
public abstract class BasePage {

    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public Locator nameLocator(String name) {
        return page.locator("text='" + name + "'");
    }

    // Проверка, что страница загружена (абстрактный метод, где каждая страница реализует свою проверку)
    public abstract boolean isPageLoaded(int timeout);

    // Метод возвращает наименование класса в скриншот, в котором его вызывают
    public static Path screenshotPath(Class<?> clazz, String suffix) {
        return Paths.get("screenshots/authProfile/"
                + clazz.getSimpleName() + "_" + suffix + ".png");
    }
}