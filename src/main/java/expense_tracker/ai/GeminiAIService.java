package expense_tracker.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class GeminiAIService {

    private final ChatClient chatClient;

    public GeminiAIService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String askGemini(String prompt) {

        String instructions =
                "All expense amounts are in Indian Rupees (INR). "
                + "Use the ₹ symbol for monetary amounts. "
                + "Respond in simple English. "
                + "Use plain text with clear headings. "
                + "Do not use Markdown symbols, hashtags or asterisks. "
                + "Keep the response concise and easy to understand.";

        return chatClient.prompt()
                .system(instructions)
                .user(prompt)
                .call()
                .content();
    }
}