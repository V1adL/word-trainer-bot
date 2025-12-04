package com.project.word_trainer_bot.bot;

import com.project.word_trainer_bot.entity.Word;
import com.project.word_trainer_bot.service.GenerationWordService;
import com.project.word_trainer_bot.service.WordService;
import com.project.word_trainer_bot.state.BotState;
import com.project.word_trainer_bot.state.SessionState;
import org.springframework.beans.factory.annotation.Autowired;
import org.telegram.telegrambots.bots.DefaultBotOptions;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;


public class WordTelegramBot extends TelegramLongPollingBot {

    @Autowired
    SessionState state;
    @Autowired
    WordService wordService;

    @Autowired
    GenerationWordService generationWordService;

    private static final String WELCOME_TEXT =
            "👋 Вітаємо у **Word Trainer Bot**!\n\n" +
                    "Я ваш персональний інструмент для ефективного поповнення словникового запасу англійських слів. " +
                    "Оберіть дію в меню нижче, щоб розпочати:\n\n" +
                    "**Основні функції:**\n" +
                    "   •   AI генерація: Автоматичне створення нових слів для вивчення.\n" +
                    "   •   Ручне введення: Додавання слів та перекладів власноруч.\n" +
                    "   •   Тренування слів: Тестування для закріплення вивчених слів.\n\n";

    public WordTelegramBot(DefaultBotOptions options, String botToken) {
        super(options, botToken);
    }


    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage() && update.getMessage().hasText()) {

            String message = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();
            SendMessage messageToSend = new SendMessage();
            if (message.equals("/start")) {

                messageToSend.setChatId(chatId);
                messageToSend.setText(WELCOME_TEXT);
                messageToSend.setReplyMarkup(KeyboardFactory.mainKeyboardMarkup());
                executeMessage(messageToSend);

            } else if (state.getUserState(chatId) == BotState.WAITING_FOR_MANUAL_WORD) {
                handleManualWordInput(chatId, message);
            } else if (state.getUserState(chatId) == BotState.WAITING_FOR_QUIZ_ANSWER) {
                handleQuizAnswer(chatId, message);
            }
        } else if (update.hasCallbackQuery()) {
            String callBackMessage = update.getCallbackQuery().getData();
            long chatId = update.getCallbackQuery().getMessage().getChatId();
            int messageId = update.getCallbackQuery().getMessage().getMessageId();
            SendMessage sendMessage = new SendMessage();
            switch (callBackMessage) {
                case "WORD_GENERATION":
                    handleAIWordGeneration(chatId);
                    break;

                case "ENTERING_WORD":
                    state.updateUserState(chatId, BotState.WAITING_FOR_MANUAL_WORD);

                    editMessage(chatId, messageId,
                            "Будь ласка введіть слово та перевод у форматі (Apple - яблоко)",
                            KeyboardFactory.returnMarkup());
                    break;

                case "WORD_TRAINING":
                    state.updateUserState(chatId, BotState.WAITING_FOR_QUIZ_ANSWER);

                    editMessage(chatId, messageId,
                            handleTrainingStart(chatId),
                            KeyboardFactory.returnMarkup());
                    break;

                case "RETURN":

                    editMessage(chatId, messageId,
                            WELCOME_TEXT,
                            KeyboardFactory.mainKeyboardMarkup());
                    state.updateUserState(chatId,BotState.NONE);
                    break;
            }
        }


    }

    private void editMessage(long chatId, int messageId, String text, InlineKeyboardMarkup markup) {
        EditMessageText editMessage = EditMessageText.builder()
                .chatId(chatId)
                .messageId(messageId)
                .text(text)
                .replyMarkup(markup)
                .build();
        try {
            execute(editMessage);
        } catch (TelegramApiException e) {

            System.err.println("Помилка редагування повідомлення: " + e.getMessage());

        }
    }


    private void handleAIWordGeneration(Long chatId) {
        sendMessage(chatId, "Генерація слова... Зачекайте.");
        String aiResponse = generationWordService.wordGenerator();

        String[] parts = aiResponse.split("-", 2);
        if (parts.length != 2) {
            throw new IllegalArgumentException("Невірний формат відповіді AI.");
        }

        String englishWord = parts[0].trim();
        String translation = parts[1].trim();

        Word savedWord = wordService.addNewWord(chatId, englishWord, translation);

        SendMessage messageToSend = new SendMessage();
        messageToSend.setChatId(chatId);
        messageToSend.setText("Слово " + savedWord.getEnglishWord() + " - " + savedWord.getTranslation() + ", було успішно додано до словника!");
        state.updateUserState(chatId,BotState.NONE);
        messageToSend.setReplyMarkup(KeyboardFactory.returnMarkup());
        executeMessage(messageToSend);
    }

    private void handleManualWordInput(Long chatId, String messageText) {
        SendMessage messageToSend = new SendMessage();
        messageToSend.setChatId(chatId);
        if (!messageText.contains("-")) {
            messageToSend.setText("Помилка формата! Будь ласка введіть слово та перевод у форматі (Apple - яблоко)");
            messageToSend.setReplyMarkup(KeyboardFactory.returnMarkup());
            executeMessage(messageToSend);
            return;
        }
        String[] parts = messageText.trim().split("-", 2);
        String englishWord = parts[0].trim();
        String ukrainianWord = parts[1].trim();


        if (!englishWord.matches("[A-Za-z]+")) {
            messageToSend.setText("Перше слово має бути англійським! Наприклад: Apple - яблоко");
            messageToSend.setReplyMarkup(KeyboardFactory.returnMarkup());
            executeMessage(messageToSend);
            return;
        }

        if (!ukrainianWord.matches("[А-Яа-яЇїІіЄєҐґ']+")) {
            messageToSend.setText("Друге слово має бути українським! Наприклад: Apple - яблоко");
            messageToSend.setReplyMarkup(KeyboardFactory.returnMarkup());
            executeMessage(messageToSend);
            return;
        }
        Word word = wordService.addNewWord(chatId, englishWord, ukrainianWord);

        messageToSend.setText("Слово " + word.getEnglishWord() + " - " + word.getTranslation() + ", було успішно додано до словника!");

        messageToSend.setReplyMarkup(KeyboardFactory.returnMarkup());
        executeMessage(messageToSend);

    }

    private String handleTrainingStart(Long chatId) {

        Word word = wordService.getRandomWordToTrain(chatId);
        if (word == null) {
            return "Більше нема слів для вивчення";

        }
        state.addWord(chatId, word);
        return "Як переводиться слово " + word.getEnglishWord() + " ?";

    }

    private void handleQuizAnswer(Long chatId, String userAnswer) {
        Word word = state.getCurrentWord(chatId);
        String responseText;
        if (word != null) {
            if (userAnswer.trim().equalsIgnoreCase(word.getTranslation())) {
                wordService.markAsLearned(word);
                responseText = "Вітаю! Слово " + word.getEnglishWord() + " успішно вивчено!";
                state.updateUserState(chatId, BotState.NONE);
            }

            else {

                responseText = "Неправильно! Спробуйте ще раз.";
                state.updateUserState(chatId, BotState.WAITING_FOR_QUIZ_ANSWER);
            }

            SendMessage messageToSend = new SendMessage();
            messageToSend.setChatId(chatId);
            messageToSend.setText(responseText);

            messageToSend.setReplyMarkup(KeyboardFactory.returnMarkup());

            executeMessage(messageToSend);



        }
    }

    private void sendMessage(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(text);
        executeMessage(message);
    }

    private void executeMessage(SendMessage sendMessage) {
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getBotUsername() {
        return "RecordingPpl_bot";
    }
}
