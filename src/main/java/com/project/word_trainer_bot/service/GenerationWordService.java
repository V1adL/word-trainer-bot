package com.project.word_trainer_bot.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GenerationWordService {
    @Value("${gemini.api.key}")
    private String apiKey;

    public String wordGenerator() {
        Client client = Client.builder().apiKey(apiKey).build();

        String prompt = "Give me one common B1-level English word and its Ukrainian translation. " +
                "Return ONLY the word and translation separated by a hyphen. Example: 'Apple - Яблуко'";

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        prompt,
                        null);

        return response.text();
    }
}
