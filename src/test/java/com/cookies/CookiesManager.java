package com.cookies;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.options.Cookie;
import com.microsoft.playwright.options.SameSiteAttribute;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class CookiesManager {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    // расположение файла cookies
    public static final Path DEFAULT_PATH = Path.of("src/test/resources/json/cookies.json");

    private CookiesManager() {}

    // сохранение полученные куки по выбранному пути
    public static void save(BrowserContext context) throws IOException {
        save(context, DEFAULT_PATH);
    }


    public static void save(BrowserContext context, Path path) throws IOException {
        List<Cookie> cookies = context.cookies();
        Files.createDirectories(path.getParent());
        MAPPER.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), cookies);
        System.out.println("✅ Cookies сохранены: " + cookies.size() + " шт. → " + path.toAbsolutePath());
    }

    // загрузка ранее сохраненённых куки
    public static void load(BrowserContext context) throws IOException {
        load(context, DEFAULT_PATH);
    }

    public static void load(BrowserContext context, Path path) throws IOException {
        if (!Files.exists(path)) {
            throw new IllegalStateException(
                    "❌ Файл cookies не найден: " + path.toAbsolutePath() +
                            "\nЗапустите AuthBootstrapTest для его создания.");
        }

        // 1) Читаем как «сырой» список Map
        List<Map<String, Object>> raw = MAPPER.readValue(
                path.toFile(), new TypeReference<List<Map<String, Object>>>() {});

        // 2) Маппим в Playwright Cookie вручную
        List<Cookie> cookies = new ArrayList<>(raw.size());
        for (Map<String, Object> m : raw) {
            Cookie c = new Cookie(
                    String.valueOf(m.get("name")),
                    String.valueOf(m.get("value"))
            );
            if (m.get("domain")   != null) c.setDomain(String.valueOf(m.get("domain")));
            if (m.get("path")     != null) c.setPath(String.valueOf(m.get("path")));
            if (m.get("expires")  instanceof Number n) c.setExpires(n.doubleValue());
            if (m.get("httpOnly") instanceof Boolean b) c.setHttpOnly(b);
            if (m.get("secure")   instanceof Boolean b) c.setSecure(b);
            if (m.get("sameSite") != null) {
                c.setSameSite(SameSiteAttribute.valueOf(String.valueOf(m.get("sameSite"))));
            }
            cookies.add(c);
        }

        context.addCookies(cookies);
        System.out.println("✅ Cookies загружены: " + cookies.size() + " шт.");
    }
}
