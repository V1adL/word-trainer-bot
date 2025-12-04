package com.project.word_trainer_bot.state;

import com.project.word_trainer_bot.entity.Word;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
@Component
public class SessionState {
    Map<Long,BotState> userState = new HashMap<>();
    Map <Long, Word> currentWords= new HashMap<>();
    public void updateUserState(Long chatId,BotState state){
        userState.put(chatId,state);
    }
    public BotState getUserState(Long chatId){
        return userState.get(chatId);
    }
    public void addWord(Long chaId, Word word){
        currentWords.put(chaId,word);
    }
    public Word getCurrentWord(Long chatId){
       return currentWords.get(chatId);
    }

}
