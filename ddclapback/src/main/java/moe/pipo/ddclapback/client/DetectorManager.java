package moe.pipo.ddclapback.client;

import moe.pipo.ddclapback.api.InsultDetector;

public class DetectorManager
{
    private static InsultDetector currentDetector;

    private DetectorManager()
    {}

    public static void setCurrentDetector(InsultDetector detector)
    {
        currentDetector = detector;
    }

    public static boolean isInsult(String message)
    {
        return currentDetector.isInsult(message);
    }
}