package ru.yandex.practicum.sleeptracker;

import java.util.function.Function;

public class MinSessionLength implements Function<SleepingLog, Long> {
    public Long apply(SleepingLog sleepingLog) {
        return sleepingLog.logList.stream()
                .min((s1, s2)
                                -> Long.compare(s1.getLengthInMinutes(), s2.getLengthInMinutes()))
                .get().getLengthInMinutes();
    }

    @Override
    public String toString() {
        return "минимальная продолжительность сессии (в минутах)";
    }
}
