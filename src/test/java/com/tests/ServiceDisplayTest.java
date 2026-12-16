package com.tests;

import com.pages.services.authProfile.DomaMainMenuPage;
import com.tests.base.MobileBaseTest;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServiceDisplayTest extends MobileBaseTest {

    @Test
    @DisplayName("Отображение МиниАпп 'Услуги' и 'Заселение'")
    @Description("Отображение МиниАпп для конкретного адреса и пользователя")
    public void testForServiceDisplay() {
        // Создаем объект главного окна Doma
        DomaMainMenuPage domaMainMenuPage = new DomaMainMenuPage(page);
        // Проверяем отображение МиниАпп 'Услуги' и 'Заселение'
        assertTrue(domaMainMenuPage.displayingMenuAtAddress().isPageLoaded(10000),
                "МиниАпп 'Услуги' и 'Заселение' не загрузились");
    }
}
