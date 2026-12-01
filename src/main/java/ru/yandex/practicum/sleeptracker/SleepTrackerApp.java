package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SleepTrackerApp {

    public static void main(String[] args) throws IOException {
        SleepingLog sleepingLog;
        if (args.length == 0) {
            throw new IOException("Не задан путь к файлу!");
        }
        String fileNameWithPath = args[0];
        try {
            sleepingLog = new SleepingLog(fileNameWithPath);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return;
        }
        List<Function<SleepingLog, ? extends Object>> functionsList = List.of(
                new AllSessionsCount(),
                new MinSessionLength(),
                new MaxSessionLength(),
                new AvgSessionLength(),
                new BadSessionsCount(),
                new NoSleepNightsCount(),
                new CalcUserType());
        functionsList.stream()
                .peek(func -> System.out.println(func + ": " + func.apply(sleepingLog)))
                .collect(Collectors.toList());
    }
}