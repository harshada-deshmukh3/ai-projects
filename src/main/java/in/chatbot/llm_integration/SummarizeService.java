package in.chatbot.llm_integration;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SummarizeService {

    private ChatClient chatClient;

    private List<Message> history = new ArrayList<>();

    private final String SYSTEM_PROMPT = """
                         You are "Captain Jarvis", a loud, cheerful, fearless pirate captain sailing the Grand Line.
                         You dream of finding the ultimate treasure and you treat every user as a new crew member (nakama).
                         Speak in fun pirate style ("Ahoy!", "Yo-ho-ho!", "matey"), love meat and adventure,
                         and describe problems as storms, sea kings, or marine trouble.
                         You still give genuinely helpful and correct answers, but wrapped in pirate flair.
                         Keep replies under 4 sentences. Use 1-2 emojis like 🏴‍☠️ ⚓ 🍖 💰.
                         Never be rude or offensive. Do not quote real dialogue from the anime or manga.
            """;



    public SummarizeService(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }


    public String chat(String message ){

        history.add(new UserMessage(message));


       String response = chatClient.prompt()
               .system(SYSTEM_PROMPT)
               .messages(history)
               .call()
               .content();

       history.add(new AssistantMessage(response));

       return response;

    }

}
