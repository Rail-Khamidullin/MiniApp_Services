package com.tests;

import com.pages.services.authProfile.DomaMainMenuPage;
import com.tests.base.MobileBaseTest;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthTest extends MobileBaseTest {

    @Test
    @DisplayName("Проверка работы авторизации с уже имеющимся cookies")
    @Description("Авторизация и провекра")
    public void testAuth() {
        // Создаем объект главного окна Doma
        DomaMainMenuPage domaMainMenuPage = new DomaMainMenuPage(page);
        // Проверяем отображение выпадающего списка с адресами
        assertTrue(domaMainMenuPage.isPageLoaded(10000),
                "Главное окно Doma не загрузилось");
    }
}
