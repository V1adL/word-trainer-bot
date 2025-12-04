package com.project.word_trainer_bot.service;

import com.project.word_trainer_bot.entity.Word;
import com.project.word_trainer_bot.repository.WordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WordService {
    @Autowired
    private WordRepository wordRepository;

    public Word addNewWord(Long chatId,String englishWord, String translation){
        return wordRepository.save(new Word(chatId,englishWord,translation));
    }
    public Word getRandomWordToTrain(Long chatId) {

        return wordRepository.findRandomWordByChatIdAndIsLearnedFalse(chatId);
    }

    public void markAsLearned(Word word){
        word.setLearned(true);
        wordRepository.save(word);

    }

}
