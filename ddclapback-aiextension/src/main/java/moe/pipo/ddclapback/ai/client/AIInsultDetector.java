package moe.pipo.ddclapback.ai.client;

import moe.pipo.ddclapback.api.InsultDetector;

public class AIInsultDetector implements InsultDetector
{
    private OpenAIClient aiClient;

    private String prompt;
    private double temperature = 0d;

    public AIInsultDetector()
    {

    }

    public void setAIClient(OpenAIClient aiClient)
    {
        this.aiClient = aiClient;
    }

    public void setPrompt(String prompt)
    {
        this.prompt = prompt;
    }

    public void setTemperature(double temperature)
    {
        this.temperature = temperature;
    }

    @Override
    public boolean isInsult(String message)
    {
        String answer = aiClient.ask(String.format(prompt, message), temperature);
        return "Yes".equals(answer);
    }
}
