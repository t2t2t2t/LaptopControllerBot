package com.study;

import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

import java.io.FileInputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {

        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
        } catch (Exception e) {
            System.err.println("Ошибка загрузки config.properties: " + e.getMessage());
            return;
        }

        String botToken = props.getProperty("bot.token");
        if (botToken == null || botToken.isEmpty()) {
            System.err.println("Токен бота не найден в config.properties");
            return;
        }

        try {
            TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication();

            botsApplication.registerBot(botToken, new TGBot(botToken));
            Thread.currentThread().join();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}