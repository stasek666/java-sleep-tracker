package ru.yandex.practicum.sleeptracker;

import java.util.function.Function;

public class BadSessionsCount implements Function<SleepingLog, Long> {
    public Long apply(SleepingLog sleepingLog) {
        return sleepingLog.logList.stream()
                .filter(sleepingSession -> sleepingSession.sleepingQuality.equals(SleepingQuality.BAD))
                .count();
    }

    @Override
    public String toString() {
        return "количество сессий с плохим качеством сна";
    }
}
