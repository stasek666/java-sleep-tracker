package ru.yandex.practicum.sleeptracker;

import java.time.LocalTime;
import java.util.function.Function;

public class CalcUserType implements Function<SleepingLog, UserType> {

    private static final LocalTime NIGTH_END = LocalTime.of(6,0);
    private static final LocalTime OWL_BEGIN = LocalTime.of(23,0);
    private static final LocalTime OWL_END = LocalTime.of(9,0);
    private static final LocalTime LARK_BEGIN = LocalTime.of(22,0);
    private static final LocalTime LARK_END = LocalTime.of(7,0);
    private static final LocalTime MIDDAY = LocalTime.of(12,0);

    private Boolean isAfterNightTime(LocalTime timeStart, LocalTime timeForCompare) {
        if (timeForCompare.isBefore(MIDDAY)) {
            return true;
        }
        return timeForCompare.isAfter(timeStart);
    }

    private Boolean isBeforeNightTime(LocalTime timeStart, LocalTime timeForCompare) {
        if (timeForCompare.isBefore(MIDDAY)) {
            return false;
        }
        return timeForCompare.isBefore(timeStart);
    }

    public UserType apply(SleepingLog sleepingLog) {
        long owlCount = sleepingLog.logList.stream()
                .filter(sleepingSession -> !sleepingSession.sleepBeginTime.toLocalDate().isEqual(sleepingSession.sleepEndTime.toLocalDate()) || sleepingSession.sleepBeginTime.toLocalTime().isBefore(NIGTH_END))
                .filter(sleepingSession -> isAfterNightTime(OWL_BEGIN, sleepingSession.sleepBeginTime.toLocalTime()) && sleepingSession.sleepEndTime.toLocalTime().isAfter(OWL_END))
                .count();
        long larkCount = sleepingLog.logList.stream()
                .filter(sleepingSession -> !sleepingSession.sleepBeginTime.toLocalDate().isEqual(sleepingSession.sleepEndTime.toLocalDate()) || sleepingSession.sleepBeginTime.toLocalTime().isBefore(NIGTH_END))
                .filter(sleepingSession -> isBeforeNightTime(LARK_BEGIN, sleepingSession.sleepBeginTime.toLocalTime()) && sleepingSession.sleepEndTime.toLocalTime().isBefore(LARK_END))
                .count();
        if (owlCount > larkCount) {
            return UserType.OWL;
        } else if (owlCount < larkCount) {
            return UserType.LARK;
        }
        return UserType.PIGEON;
    }

    @Override
    public String toString() {
        return "классификация пользователя (сова/жаворонок/голубь)";
    }
}
