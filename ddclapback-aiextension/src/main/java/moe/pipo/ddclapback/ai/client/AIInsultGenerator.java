package moe.pipo.ddclapback.ai.client;

import moe.pipo.ddclapback.api.InsultGenerator;

public class AIInsultGenerator implements InsultGenerator
{
    private OpenAIClient client;

    private String prompt;
    private double temperature;

    public AIInsultGenerator()
    {
    }

    public void setAIClient(OpenAIClient client)
    {
        this.client = client;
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
    public String generate(String playerName, String message)
    {
        return client.ask(String.format(prompt, playerName, message), temperature);
    }
}
