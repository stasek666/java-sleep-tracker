package ru.yandex.practicum.sleeptracker;

import java.util.function.Function;

public class MaxSessionLength implements Function<SleepingLog, Long> {
    public Long apply(SleepingLog sleepingLog) {
        return sleepingLog.logList.stream()
                .max((s1, s2)
                        -> Long.compare(s1.getLengthInMinutes(), s2.getLengthInMinutes()))
                .get().getLengthInMinutes();
    }

    @Override
    public String toString() {
        return "максимальная продолжительность сессии (в минутах)";
    }
}
