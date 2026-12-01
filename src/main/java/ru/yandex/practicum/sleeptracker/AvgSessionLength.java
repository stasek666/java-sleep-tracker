package ru.yandex.practicum.sleeptracker;

import java.util.function.Function;

public class AvgSessionLength implements Function<SleepingLog, Long> {
    public Long apply(SleepingLog sleepingLog) {
        return Math.round(sleepingLog.logList.stream()
                .mapToLong(SleepingSession::getLengthInMinutes)
                .average().getAsDouble());
    }

    @Override
    public String toString() {
        return "средняя продолжительность сессии (в минутах)";
    }
}
