package io.nghlong3004.traveltimeanalyzed.util;

import io.nghlong3004.traveltimeanalyzed.configuration.ApplicationConfiguration;
import io.nghlong3004.traveltimeanalyzed.telegram.TelegramBot;
import io.nghlong3004.traveltimeanalyzed.telegram.TelegramSender;

public final class ObjectContainer {

    private final static ApplicationConfiguration APPLICATION = ApplicationConfiguration.getInstance();

    private final static TelegramSender TELEGRAM_SENDER = TelegramSender.getInstance(APPLICATION.getTelegramToken());

    private final static TelegramBot TELEGRAM_BOT = TelegramBot.getInstance();

    public static ApplicationConfiguration getApplication() {
        return APPLICATION;
    }

    public static TelegramSender getTelegramSender() {
        return TELEGRAM_SENDER;
    }

    public static TelegramBot getTelegramBot() {
        return TELEGRAM_BOT;
    }

}
