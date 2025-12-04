package com.project.word_trainer_bot.config;

import com.project.word_trainer_bot.bot.WordTelegramBot;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.bots.DefaultBotOptions;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramBot;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class TelegramBotConfig {
    @Bean
    public TelegramBot telegramBot(@Value(value = "${telegram.bot.token}" ) String token,
                                   TelegramBotsApi telegramBotsApi) throws TelegramApiException {
        DefaultBotOptions botOptions = new DefaultBotOptions();
        WordTelegramBot bot = new WordTelegramBot(botOptions,token);
        telegramBotsApi.registerBot(bot);

        return bot;
    }

    @Bean
    public TelegramBotsApi telegramBotsApi() throws TelegramApiException {
        return new TelegramBotsApi(DefaultBotSession.class);
    }
}
