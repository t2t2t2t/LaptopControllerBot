package com.study;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.awt.event.KeyEvent;

public class TGBot implements LongPollingSingleThreadUpdateConsumer {
    private final TelegramClient telegramClient;

    public TGBot(String token) {
        telegramClient = new OkHttpTelegramClient(token);
    }

    private void sendMessage(String chatId, String text) {
        try {
            SendMessage message = SendMessage.builder()
                    .chatId(chatId)
                    .text(text)
                    .build();
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            System.err.println("Ошибка отправки сообщения: " + e.getMessage());
        }
    }

    @Override
    public void consume(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String chat_id = update.getMessage().getChatId().toString();
            String userMessage = update.getMessage().getText();

            if (userMessage.equals("/start") || userMessage.equals("меню")) {
                SendMessage keyboard = SendMessage.builder()
                        .chatId(chat_id)
                        .text("Выберите действие:")
                        .build();

                keyboard.setReplyMarkup(ReplyKeyboardMarkup
                        .builder()
                        .keyboardRow(new KeyboardRow("screenshot", "mute", "space", "bright", "light"))
                        .resizeKeyboard(true)
                        .build());

                try {
                    telegramClient.execute(keyboard);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
                return;
            }

            try {
                switch (userMessage) {
                    case "mute":
                        Functional.mute();
                        sendMessage(chat_id, "🔇 Звук отключен");
                        break;

                    case "space":
                        Functional.spaceButton(KeyEvent.VK_SPACE);
                        sendMessage(chat_id, "⌨️ Нажата клавиша Space");
                        break;

                    case "screenshot":
                        String screenshotPath = Functional.takeScreenshot();
                        sendMessage(chat_id, "📸 Скриншот сохранен: " + screenshotPath);
                        break;

                    case "bright":
                        Functional.decreaseBrightness();
                        sendMessage(chat_id, "🔅 Яркость уменьшена  на 20");
                        break;

                    case "light":
                        Functional.increaseBrightness();
                        sendMessage(chat_id, "🔆 Яркость увеличена на 20");
                        break;
                }
            } catch (Exception e) {
                sendMessage(chat_id, "❌ Ошибка: " + e.getMessage());
            }


        }

    }
}
