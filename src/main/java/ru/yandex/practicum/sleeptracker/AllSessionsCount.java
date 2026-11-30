package ru.yandex.practicum.sleeptracker;

import java.util.function.Function;

public class AllSessionsCount implements Function<SleepingLog, Long> {
    public Long apply(SleepingLog sleepingLog) {
        return sleepingLog.logList.stream()
                .count();
    }

    @Override
    public String toString() {
        return "общее количество сессий сна";
    }
}
