package app;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.core.http.StreamResponse;
import com.openai.models.chat.completions.ChatCompletionChunk;
import com.openai.helpers.ResponseAccumulator;
import com.openai.models.responses.Response;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import com.openai.models.chat.completions.StructuredChatCompletionCreateParams;



public class LLMService {
      private final OpenAIClient client;
      public LLMService(){
        client = OpenAIOkHttpClient.fromEnv();
      }

      public GeneratedCodeResponse generateCode(String prompt){



  StructuredChatCompletionCreateParams<GeneratedCodeResponse> params = ChatCompletionCreateParams.builder()
       .addSystemMessage("""
                    You are a programming assistant.

                    Rules:
                    - Generate clean code
                    - Explain the code simply
                    - Default language is Java
                    - No markdown fences
                    """)
                .addUserMessage(prompt) 
        .model(ChatModel.GPT_5_2)
        .responseFormat(GeneratedCodeResponse.class)
        .build();

    GeneratedCodeResponse response = client.chat()
            .completions()
            .create(params)
            .choices()
            .get(0)
            .message()
            .content()
            .get();

            return response;


    
}

}

