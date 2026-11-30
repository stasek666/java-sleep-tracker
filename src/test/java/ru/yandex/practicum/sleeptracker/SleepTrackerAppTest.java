package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class SleepTrackerAppTest {

    @Test
    public void testAllSessionsCountMainLog() {
        AllSessionsCount counter = new AllSessionsCount();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:15;02.10.25 07:30;GOOD",
                "02.10.25 23:50;03.10.25 06:40;NORMAL",
                "03.10.25 14:10;03.10.25 15:00;BAD",
                "03.10.25 23:40;04.10.25 08:00;GOOD"));
        Assertions.assertEquals(4L, counter.apply(log), "Неверное общее количество сессий сна");
    }

    @Test
    public void testAllSessionsCountEmptyLog() {
        AllSessionsCount counter = new AllSessionsCount();
        SleepingLog log = new SleepingLog();
        Assertions.assertEquals(0L, counter.apply(log), "Для пустого лога количество сессий должно быть 0");
    }

    @Test
    public void testAvgSessionLengthMainLog() {
        AvgSessionLength avg = new AvgSessionLength();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:15;02.10.25 07:30;GOOD",
                "02.10.25 23:50;03.10.25 06:40;NORMAL",
                "03.10.25 14:10;03.10.25 15:00;BAD",
                "03.10.25 23:40;04.10.25 08:00;GOOD"));
        Assertions.assertEquals(364L, avg.apply(log), "Неверная средняя продолжительность сессии сна");
    }

    @Test
    public void testAvgSessionLengthSingleSession() {
        AvgSessionLength avg = new AvgSessionLength();
        SleepingLog log = new SleepingLog(List.of("01.10.25 22:00;02.10.25 06:00;GOOD"));
        Assertions.assertEquals(480L, avg.apply(log), "Неверная средняя продолжительность для одной сессии сна");
    }

    @Test
    public void testBadSessionsCountMainLog() {
        BadSessionsCount counter = new BadSessionsCount();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:15;02.10.25 07:30;GOOD",
                "02.10.25 23:50;03.10.25 06:40;NORMAL",
                "03.10.25 14:10;03.10.25 15:00;BAD",
                "03.10.25 23:40;04.10.25 08:00;GOOD"));
        Assertions.assertEquals(1L, counter.apply(log), "Неверное количество сессий с плохим качеством сна");
    }

    @Test
    public void testBadSessionsCountNoBadSessions() {
        BadSessionsCount counter = new BadSessionsCount();
        SleepingLog log = new SleepingLog(List.of("01.10.25 22:00;02.10.25 06:00;GOOD"));
        Assertions.assertEquals(0L, counter.apply(log), "Количество сессий с плохим качеством сна должно быть 0");
    }

    @Test
    public void testCalcUserTypeOwl() {
        CalcUserType calc = new CalcUserType();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:30;02.10.25 10:00;GOOD",
                "02.10.25 23:45;03.10.25 09:30;GOOD"));
        Assertions.assertEquals(UserType.OWL, calc.apply(log), "Пользователь должен быть классифицирован, как сова");
    }

    @Test
    public void testCalcUserTypeLark() {
        CalcUserType calc = new CalcUserType();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 21:00;02.10.25 05:00;GOOD",
                "02.10.25 21:30;03.10.25 06:00;GOOD"));
        Assertions.assertEquals(UserType.LARK, calc.apply(log), "Пользователь должен быть классифицирован, как жаворонок");
    }

    @Test
    public void testMaxSessionLengthMainLog() {
        MaxSessionLength max = new MaxSessionLength();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:15;02.10.25 07:30;GOOD",
                "02.10.25 23:50;03.10.25 06:40;NORMAL",
                "03.10.25 14:10;03.10.25 15:00;BAD",
                "03.10.25 23:40;04.10.25 08:00;GOOD"));
        Assertions.assertEquals(500L, max.apply(log), "Неверная максимальная продолжительность сессии сна");
    }

    @Test
    public void testMaxSessionLengthSingleSession() {
        MaxSessionLength max = new MaxSessionLength();
        SleepingLog log = new SleepingLog(List.of("01.10.25 22:00;02.10.25 06:00;GOOD"));
        Assertions.assertEquals(480L, max.apply(log), "Неверная максимальная продолжительность для одной сессии сна");
    }

    @Test
    public void testMinSessionLengthMainLog() {
        MinSessionLength min = new MinSessionLength();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:15;02.10.25 07:30;GOOD",
                "02.10.25 23:50;03.10.25 06:40;NORMAL",
                "03.10.25 14:10;03.10.25 15:00;BAD",
                "03.10.25 23:40;04.10.25 08:00;GOOD"));
        Assertions.assertEquals(50L, min.apply(log), "Неверная минимальная продолжительность сессии сна");
    }

    @Test
    public void testMinSessionLengthSingleSession() {
        MinSessionLength min = new MinSessionLength();
        SleepingLog log = new SleepingLog(List.of("01.10.25 22:00;02.10.25 06:00;GOOD"));
        Assertions.assertEquals(480L, min.apply(log), "Неверная минимальная продолжительность для одной сессии сна");
    }

    @Test
    public void testNoSleepNightsCountWithGap() {
        NoSleepNightsCount counter = new NoSleepNightsCount();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:00;02.10.25 07:00;GOOD",
                "03.10.25 23:00;04.10.25 07:00;GOOD"));
        Assertions.assertEquals(1L, counter.apply(log), "Неверное количество бессонных ночей с разрывом по датам");
    }

    @Test
    public void testNoSleepNightsCountNoGaps() {
        NoSleepNightsCount counter = new NoSleepNightsCount();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:00;02.10.25 07:00;GOOD",
                "02.10.25 23:00;03.10.25 07:00;GOOD"));
        Assertions.assertEquals(0L, counter.apply(log), "Количество бессонных ночей без разрывов по датам должно быть 0");
    }

    @Test
    public void testNoSleepNightsCountSingleSession() {
        NoSleepNightsCount counter = new NoSleepNightsCount();
        SleepingLog log = new SleepingLog(List.of("01.10.25 22:00;02.10.25 06:00;GOOD"));
        Assertions.assertEquals(0L, counter.apply(log), "Количество бессонных ночей для одной сессии сна должно быть 0");
    }

    @Test
    public void testNoSleepNightsCountMultipleGaps() {
        NoSleepNightsCount counter = new NoSleepNightsCount();
        SleepingLog log = new SleepingLog(List.of(
                "01.10.25 23:00;02.10.25 07:00;GOOD",
                "03.10.25 23:00;04.10.25 07:00;GOOD",
                "05.10.25 23:00;06.10.25 07:00;GOOD"));
        Assertions.assertEquals(2L, counter.apply(log), "Неверное количество бессонных ночей с несколькими разрывами по датам");
    }
}
