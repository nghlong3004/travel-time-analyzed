package io.nghlong3004.traveltimeanalyzed.telegram;

import io.nghlong3004.traveltimeanalyzed.util.ObjectContainer;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Slf4j
public class TelegramBot {
    @Getter
    private static final TelegramBot instance = new TelegramBot();
    private final TelegramBotsLongPollingApplication botsLongPollingApplication;

    public void start() {
        try {
            LongPollingSingleThreadUpdateConsumer updateConsumerService = getTelegramUpdateConsumer();
            log.debug("Register Bot Telegram...");
            botsLongPollingApplication.registerBot(getToken(), updateConsumerService);
            log.debug("Register Successfully");
            join();
        } catch (TelegramApiException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private LongPollingSingleThreadUpdateConsumer getTelegramUpdateConsumer() {
        return TelegramUpdateConsumer.builder().sender(ObjectContainer.getTelegramSender()).build();
    }

    private String getToken() {
        return ObjectContainer.getApplication().getTelegramToken();
    }

    private void join() throws InterruptedException {
        Thread.currentThread().join();
    }

    private TelegramBot() {
        botsLongPollingApplication = new TelegramBotsLongPollingApplication();
    }

}
