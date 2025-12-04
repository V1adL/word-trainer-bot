package com.project.word_trainer_bot.repository;

import com.project.word_trainer_bot.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WordRepository extends JpaRepository<Word,Long> {
    @Query(value = "SELECT * FROM words WHERE chat_id = :chatId AND is_learned = false ORDER BY RANDOM() LIMIT 1", nativeQuery = true)
    public Word findRandomWordByChatIdAndIsLearnedFalse(@Param("chatId") Long chatId);
}
