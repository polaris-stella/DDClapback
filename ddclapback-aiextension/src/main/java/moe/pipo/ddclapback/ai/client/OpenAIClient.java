package moe.pipo.ddclapback.ai.client;

import com.google.gson.*;
import moe.pipo.ddclapback.ai.DdcAIExt;
import okhttp3.*;

import java.io.IOException;
import java.net.Proxy;

public class OpenAIClient
{
    private Proxy proxy;
    private String apiHost;
    private String apiKey;
    private String model;
    private int maxRetries = 3;

    public OpenAIClient()
    {
    }

    public void setProxy(Proxy proxy)
    {
        this.proxy = proxy;
    }

    public void setApiHost(String apiHost)
    {
        this.apiHost = apiHost;
    }

    public void setApiKey(String apiKey)
    {
        this.apiKey = apiKey;
    }

    public void setModel(String model)
    {
        this.model = model;
    }

    public void setMaxRetries(int maxRetries)
    {
        this.maxRetries = maxRetries;
    }

    public String ask(String prompt, double temperature)
    {
        for (int i = 0; i < maxRetries; i++)
        {
            try
            {
                String reply = doRequestSync(prompt, temperature);
                if (reply == null || isRequestDenied(reply))
                {
                    return reply;
                }
            } catch (IOException e)
            {
                DdcAIExt.LOGGER.error("Failed to get answer, retrying", e);
            }
        }
        throw new IllegalArgumentException("AI has denied our request after " + maxRetries +
                ". It means your prompt is invalid or incomplete. " +
                "Please check your prompt!");
    }

    private JsonObject createJsonRequestBody(String prompt, double temperture)
    {
        JsonObject root = new JsonObject();
        root.addProperty("model", model);
        // Messages array
        JsonArray messages = new JsonArray();
        /*
        JsonObject sys = new JsonObject();
        sys.addProperty("role", "system");
        sys.addProperty("content", "你是一个有帮助的助手。")messages;
        messages.add(sys);
        */
        JsonObject user = new JsonObject();
        user.addProperty("role", "user");
        // User prompt
        user.addProperty("content", prompt);
        messages.add(user);
        root.add("messages", messages);
        root.addProperty("temperature", temperture);
        return root;
    }

    private String doRequestSync(String prompt, double temperture) throws IOException
    {
        OkHttpClient httpClient = new OkHttpClient.Builder()
                .proxy(proxy)
                .build();

        RequestBody body = RequestBody.create(MediaType.get("application/json; charset=utf-8"), createJsonRequestBody(prompt, temperture).toString());

        Request request = new Request.Builder().url(apiHost + "/v1/chat/completions").addHeader("Authorization", "Bearer " + apiKey).post(body).build();
        try (Response resp = httpClient.newCall(request).execute())
        {
            String respBody = resp.body().string();
            if (!resp.isSuccessful())
            {
                throw new IOException("AI request failed: " + resp.code() + " " + resp.message() + " body=" + respBody);
            } else
            {
                return parseChatCompletionResponse(respBody);
            }
        }
    }

    private static String parseChatCompletionResponse(String jsonText)
    {
        JsonObject root = JsonParser.parseString(jsonText).getAsJsonObject();

        if (!root.has("choices")) return null;
        JsonArray choices = root.getAsJsonArray("choices");
        if (choices.isEmpty()) return null;

        // Two common patterns: choices[*].message.content or choices[*].text
        JsonObject first = choices.get(0).getAsJsonObject();
        if (first.has("message"))
        {
            JsonObject message = first.getAsJsonObject("message");
            if (message.has("content"))
            {
                return message.get("content").getAsString().trim();
            }
        }
        if (first.has("text"))
        {
            return first.get("text").getAsString().trim();
        }
        return null;
    }

    private boolean isRequestDenied(String answer)
    {
        // If the answer starts with "抱歉" or "对不起", it means the AI has denied our request.
        if (answer == null)
        {
            return true;
        }
        return !(answer.startsWith("抱歉") || answer.startsWith("对不起"));
    }
}
