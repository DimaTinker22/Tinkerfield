package ru.vsu.cs.oop26.g14.logachev_d_o.my_set_lib;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;

        while (alarmTime == null) {
            try {
                System.out.print("Введите время будильника (Часы:Минуты:Секунды): ");
                String inputTime = scanner.nextLine();

                alarmTime = LocalTime.parse(inputTime, formatter);
                System.out.println("Будильник установлен на " + alarmTime);
            }
            catch (DateTimeParseException e) {
                System.out.println("Неправильный формат. Надо вводить Часы:Минуты:Секунды");
            }
            AlarmClock alarmClock = new AlarmClock(alarmTime);
            Thread alarmThread = new Thread(alarmClock);
            alarmThread.start();
            scanner.close();
        }
    }
}
