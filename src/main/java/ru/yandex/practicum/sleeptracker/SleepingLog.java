package ru.yandex.practicum.sleeptracker;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class SleepingLog {
    public static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
    public final ArrayList<SleepingSession> logList = new ArrayList<>();

    public SleepingLog() {

    }

    private void readFileLine(String fileLine) {
        LocalDateTime beginTime = LocalDateTime.parse(fileLine.substring(0, 14), DATE_TIME_FORMATTER);
        LocalDateTime endTime = LocalDateTime.parse(fileLine.substring(15, 29), DATE_TIME_FORMATTER);
        SleepingQuality sleepingQuality;
        switch (fileLine.substring(30)) {
            case "GOOD":
                sleepingQuality =  SleepingQuality.GOOD;
                break;
            case "BAD":
                sleepingQuality =  SleepingQuality.BAD;
                break;
            case "NORMAL":
                sleepingQuality =  SleepingQuality.NORMAL;
                break;
            default: return;
        };
        logList.add(new SleepingSession(beginTime, endTime, sleepingQuality));
    }

    SleepingLog(List<String> lines) {
        lines.forEach(this::readFileLine);
    }

    SleepingLog(String fileName) throws IOException {
        try (FileReader fileReader = new FileReader(fileName); BufferedReader br = new BufferedReader(fileReader)) {
            br.lines().forEach(this::readFileLine);
        } catch (FileNotFoundException e) {
            throw new IOException(e);
        }
    }

}
