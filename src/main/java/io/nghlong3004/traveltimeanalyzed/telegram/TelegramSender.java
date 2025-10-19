package io.nghlong3004.traveltimeanalyzed.telegram;

import lombok.extern.slf4j.Slf4j;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Slf4j
public class TelegramSender {

    private static TelegramSender instance;
    private final TelegramClient client;

    public void sendText(Long chatId, String text) {
        try {
            client.execute(SendMessage.builder().chatId(chatId).text(text).build());
            log.debug("Sent text to chatId={}: {}", chatId, text);
        } catch (TelegramApiException e) {
            log.error("Failed to send message to chatId={}, message = {}", chatId, e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    public static TelegramSender getInstance(String token) {
        if (instance == null) {
            instance = new TelegramSender(token);
        }

        return instance;
    }

    private TelegramSender(String token) {
        client = new OkHttpTelegramClient(token);
    }

}
