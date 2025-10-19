package io.nghlong3004.traveltimeanalyzed.telegram;

import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;

@Slf4j
@Builder
public class TelegramUpdateConsumer implements LongPollingSingleThreadUpdateConsumer {

    private final TelegramSender sender;

    @Override
    public void consume(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            log.debug("This is not a message or text");
            throw new RuntimeException("This is not a message or text");
        }
        Message message = update.getMessage();
        System.out.println(message.getText());
        sender.sendText(message.getChatId(), message.getText());
    }
}
