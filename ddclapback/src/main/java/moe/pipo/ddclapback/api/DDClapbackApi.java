package moe.pipo.ddclapback.api;

import java.util.*;
import java.util.stream.Collectors;

public class DDClapbackApi
{
    private static final Map<String, InsultDetector> NAME_DETECTOR_MAP = loadExtensions(InsultDetector.class);
    private static final Map<String, InsultGenerator> NAME_GENERATOR_MAP = loadExtensions(InsultGenerator.class);

    public static List<String> getDetectorNames()
    {
        return NAME_DETECTOR_MAP.keySet().stream().toList();
    }

    public static List<String> getGeneratorNames()
    {
        return NAME_GENERATOR_MAP.keySet().stream().toList();
    }

    @SuppressWarnings("unchecked")
    public static <T> T getDetector(Class<T> type)
    {
        return (T) NAME_DETECTOR_MAP.get(type.getSimpleName());
    }

    @SuppressWarnings("unchecked")
    public static <T> T getGenerator(Class<T> type)
    {
        return (T) NAME_GENERATOR_MAP.get(type.getSimpleName());
    }

    @SuppressWarnings("unchecked")
    public static <T> T getDetector(String name)
    {
        return (T) NAME_DETECTOR_MAP.get(name);
    }

    @SuppressWarnings("unchecked")
    public static <T> T getGenerator(String name)
    {
        return (T) NAME_GENERATOR_MAP.get(name);
    }

    private static <T> Map<String, T> loadExtensions(Class<T> type)
    {
        ServiceLoader<T> loader = ServiceLoader.load(type);
        return loader.stream().collect(Collectors.toUnmodifiableMap(
                p -> p.get().getClass().getSimpleName(),
                ServiceLoader.Provider::get
        ));
    }
}
