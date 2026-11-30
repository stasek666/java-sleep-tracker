package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SleepTrackerApp {

    public static void main(String[] args) {
        SleepingLog sleepingLog;
        try {
            sleepingLog = new SleepingLog(SleepTrackerApp.class.getClassLoader().getResource("sleep_log.txt").getPath());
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