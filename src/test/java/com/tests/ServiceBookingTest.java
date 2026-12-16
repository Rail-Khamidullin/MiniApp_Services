package com.tests;

import com.pages.MainPage;
import com.pages.services.ServicesPage;
import com.pages.services.serviceBooking.BookingHalfFootballPage;
import com.pages.services.serviceBooking.BookingPage;
import com.pages.services.serviceBooking.HalfFootballPage;
import com.tests.base.BaseTest;
import com.tests.base.MobileBaseTest;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServiceBookingTest extends BaseTest {

    @Test
    @DisplayName("Открытие главного окна МиниАпп 'Услуги'")
    @Description("Проверка отображение блока 'Услуги'")
    public void testBooking() {
        // Создаем объект главного окна МиниАпп "Услуги"
        MainPage mainPage = new MainPage(page);
        ServicesPage servicesPage = mainPage.tapToServices();
        assertTrue(servicesPage.isPageLoaded(10000), "Окно 'Услуги' не загрузилось");

        // объект BookingPage
        BookingPage bookingPage = servicesPage.tapToBookingPage();
        assertTrue(bookingPage.isPageLoaded(10000), "Окно 'Бронирование общественных и спортивных пространств' не загрузилось");

        // объект HalfFootballPage
        HalfFootballPage halfFootballPage = bookingPage.tapToHalfFootballPage();
        assertTrue(halfFootballPage.isPageLoaded(10000), "Окно 'Бронирование 1/2 футбольного поля (Габариты игрового поля 32х40 м, рекомендуемая команда 6 человек)' не загрузилось");
        // проверяем контент
        assertTrue(halfFootballPage.verifyContent(), "Описание услуги 'Бронирование 1/2 футбольного поля' не верное");

        // объект BookingHalfFootballPage
        BookingHalfFootballPage bookingHalfFootballPage = halfFootballPage.tapToBookingHalfFootballPage();
        assertTrue(bookingHalfFootballPage.isPageLoaded(10000), "Окно для выбора даты для брони футбольного поля не загрузилось");

    }
}
