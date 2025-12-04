package com.project.word_trainer_bot.bot;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

public class KeyboardFactory {
    public static InlineKeyboardMarkup mainKeyboardMarkup() {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();


        List<InlineKeyboardButton> row1 = new ArrayList<>();
        row1.add(InlineKeyboardButton.builder().text("Генерація нового слова").callbackData("WORD_GENERATION").build());
        rows.add(row1);


        List<InlineKeyboardButton> row2 = new ArrayList<>();
        row2.add(InlineKeyboardButton.builder().text("Ручне введення").callbackData("ENTERING_WORD").build());
        rows.add(row2);


        List<InlineKeyboardButton> row3 = new ArrayList<>();
        row3.add(InlineKeyboardButton.builder().text("Тренування слів").callbackData("WORD_TRAINING").build());
        rows.add(row3);

        markup.setKeyboard(rows);
        return markup;
    }
    public static InlineKeyboardMarkup returnMarkup(){
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();
        var returnButton = new InlineKeyboardButton();
        returnButton.setText("Повернутися");
        returnButton.setCallbackData("RETURN");
        row.add(returnButton);
        rows.add(row);
        markup.setKeyboard(rows);
        return markup;
    }
}
