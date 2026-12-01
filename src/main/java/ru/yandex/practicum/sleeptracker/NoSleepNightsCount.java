package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.Function;

public class NoSleepNightsCount implements Function<SleepingLog, Long> {

    private static final LocalTime NIGTH_END = LocalTime.of(6,0);
    private static final LocalTime MIDDAY = LocalTime.of(12,0);

    public Long apply(SleepingLog sleepingLog) {
        LocalDate dateBegin = sleepingLog.logList.getFirst().sleepBeginTime.toLocalDate();;
        if (sleepingLog.logList.getFirst().sleepBeginTime.toLocalTime().isAfter(MIDDAY)) {
            dateBegin = dateBegin.plusDays(1);
        }
        LocalDate dateEnd = sleepingLog.logList.getLast().sleepEndTime.toLocalDate();
        return dateBegin.datesUntil(dateEnd.plusDays(1))
                .filter(currentDate -> sleepingLog.logList.stream()
                        .noneMatch(sleepingSession -> (sleepingSession.sleepBeginTime.toLocalDate().isBefore(currentDate)
                                                                    && sleepingSession.sleepEndTime.toLocalDate().isEqual(currentDate)
                                                                    )
                                                                || (sleepingSession.sleepBeginTime.toLocalDate().isEqual(currentDate)
                                                                    && sleepingSession.sleepEndTime.toLocalDate().isEqual(currentDate)
                                                                    && sleepingSession.sleepBeginTime.toLocalTime().isBefore(NIGTH_END)
                                                                    )
                                )
                        )
                .count();
    }

    @Override
    public String toString() {
        return "количество бессонных ночей";
    }
}
