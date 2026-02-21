package com.example.AISpeedMetric.Service;

import com.example.AISpeedMetric.model.BenchMarkResult;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class SpeedoMeterService {
        /*private final ChatClient ollama;

         * private final ChatClient gemini;
         * private final ChatClient groq;
         * 
         * public SpeedoMeterService(@Qualifier("geminiClient") ChatClient gemini,
         * 
         * @Qualifier("groqClient") ChatClient groq,
         * 
         * @Qualifier("ollamaClient") ChatClient ollama) {
         * this.gemini = gemini;
         * this.groq = groq;
         * this.ollama = ollama;
         * }
         */

        public SpeedoMeterService() {
        }

        public BenchMarkResult measure(String modelName, String prompt, String userKey) {
                // Choose and build the model dynamically based on the user's key
                ChatModel client = switch (modelName.toLowerCase()) {
                        case "gemini" -> {
                                com.google.genai.Client genAiClient = com.google.genai.Client.builder()
                                                .apiKey(userKey)
                                                .build();

                                GoogleGenAiChatOptions options = GoogleGenAiChatOptions.builder()
                                                .model("gemini-2.0-flash")
                                                .temperature(0.7)
                                                .build();

                                yield GoogleGenAiChatModel.builder()
                                                .genAiClient(genAiClient)
                                                .defaultOptions(options)
                                                .build();
                        }
                        case "groq" ->
                                buildOpenAiCompatibleModel("https://api.groq.com/openai", "llama-3.3-70b-versatile",
                                                userKey);

                        case "ollama" ->
                                buildOpenAiCompatibleModel("http://localhost:11434","deepseek-r1:7b","ollama");

                        case "openai" ->
                            buildOpenAiCompatibleModel("https://api.openai.com/v1", "gpt-4o", userKey);

                        default -> throw new IllegalArgumentException("Unsupported Model: " + modelName);
                };

                long start = System.currentTimeMillis();

            ChatResponse response;
                // Execute the call
            try {
                response = client.call(new Prompt(prompt));
                // ... rest of your code
            } catch (Exception e) {
                System.err.println("CRASHED AT CLIENT.CALL: " + e.getMessage());
                e.printStackTrace(); // This will tell you if it's a Timeout or Connection Refused
                throw e;
            }

                long duration = System.currentTimeMillis() - start;
                var usage = response.getMetadata().getUsage();
                String content = response.getResult().getOutput().getText();

                // Return the result
                return new BenchMarkResult(
                                modelName,
                                duration,
                                usage.getPromptTokens(),
                                usage.getCompletionTokens(),
                                content);
        }

        private ChatModel buildOpenAiCompatibleModel(String baseUrl, String modelId, String key) {
                org.springframework.ai.openai.api.OpenAiApi api = org.springframework.ai.openai.api.OpenAiApi.builder()
                                .apiKey(key)
                                .baseUrl(baseUrl)
                                .build();
            return org.springframework.ai.openai.OpenAiChatModel.builder()
                    .openAiApi(api)
                    .defaultOptions(org.springframework.ai.openai.OpenAiChatOptions.builder()
                            .model(modelId)
                            .temperature(0.7)
                            .build())
                    .build();
        }
}
