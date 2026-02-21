
package com.example.AISpeedMetric;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

  /*
     * The entire logic has been deprecated has already been handled in SpeedoMeterService
     * because we have converted it into user input
      @Bean(name = "geminiClient")
      public ChatClient geminiClient(GoogleGenAiChatModel chatModel){
      return ChatClient.create(chatModel);
      }

      @Bean(name = "groqClient")
      public ChatClient groqClient() {
      var openAiApi = org.springframework.ai.openai.api.OpenAiApi.builder()
      .baseUrl("https://api.groq.com/openai")
      .apiKey(apiKey)
      .completionsPath("/v1/chat/completions")
      .build();

      var chatModel = org.springframework.ai.openai.OpenAiChatModel.builder()
      .openAiApi(openAiApi)
      .defaultOptions(org.springframework.ai.openai.OpenAiChatOptions.builder()
      .model("llama-3.3-70b-versatile")
      .temperature(0.7)
      .build())
      .build();

      return ChatClient.create(chatModel);
      }

      @Bean(name = "ollamaClient")
      public ChatClient OllamaClient(OllamaChatModel chatModel){
      return ChatClient.create(chatModel);
      }*/
}
