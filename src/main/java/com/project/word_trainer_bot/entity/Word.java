package com.project.word_trainer_bot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "words")
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "chat_id")
    private Long chatId;
    @Column(name = "english_word")
    private String englishWord;
    @Column(name =  "translation")
    private String translation;
    @Column(name = "is_learned")
    private boolean isLearned = false;

    public Word(Long chatId,String englishWord, String translation) {
        this.chatId = chatId;
        this.englishWord = englishWord;
        this.translation = translation;
    }
}
