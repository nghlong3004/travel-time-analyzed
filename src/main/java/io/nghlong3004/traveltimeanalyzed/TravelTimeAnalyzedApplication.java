package io.nghlong3004.traveltimeanalyzed;

import io.nghlong3004.traveltimeanalyzed.telegram.TelegramBot;
import io.nghlong3004.traveltimeanalyzed.util.ObjectContainer;

public class TravelTimeAnalyzedApplication {
    public static void main(String[] args) {
        TelegramBot bot = ObjectContainer.getTelegramBot();
        bot.start();
    }
}
