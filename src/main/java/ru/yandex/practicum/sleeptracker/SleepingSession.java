package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;
import java.time.Duration;

public class SleepingSession {
    public final LocalDateTime sleepBeginTime;
    public final LocalDateTime sleepEndTime;
    public final SleepingQuality sleepingQuality;

    SleepingSession(LocalDateTime sleepBeginTime, LocalDateTime sleepEndTime, SleepingQuality sleepingQuality) {
        this.sleepBeginTime = sleepBeginTime;
        this.sleepEndTime = sleepEndTime;
        this.sleepingQuality = sleepingQuality;
    }

    public Long getLengthInMinutes() {
        return Duration.between(sleepBeginTime, sleepEndTime).toMinutes();
    }
}
