package ru.yandex.practicum;

import java.sql.Time;
import java.util.ArrayList;
import java.util.Map;
import java.util.NavigableSet;
import java.util.TreeMap;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Group group = new Group("Yoga", Age.ADULT, 60);
        Coach coach = new Coach("Ежиков", "Александр", "Петрович");
        TimeOfDay time = new TimeOfDay(10, 0);
        TrainingSession trainingSession1 = new TrainingSession(group, coach, DayOfWeek.MONDAY, time);
        Timetable timetable = new Timetable();
        timetable.addNewTrainingSession(trainingSession1);

        Group group1 = new Group("BJJ", Age.CHILD, 120);
        Coach coach1 = new Coach("Антонов", "Владислав", "Антонович");
        TimeOfDay time1 = new TimeOfDay(16, 0);
        TrainingSession trainingSession2 = new TrainingSession(group1, coach1, DayOfWeek.TUESDAY, time1);
        timetable.addNewTrainingSession(trainingSession2);

        for (TrainingSession trainingSession: timetable.getTrainingSessionsForDayAndTime(DayOfWeek.TUESDAY, new TimeOfDay(16,0))){
            System.out.println(trainingSession);
        }

//        NavigableSet<TimeOfDay> timeOfDays = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).navigableKeySet();
//        TreeMap<TimeOfDay, ArrayList<TrainingSession>> treeMap = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
//
//
//        for (TimeOfDay timeN: timeOfDays){
//            System.out.println(timeN);
//            for (TrainingSession trainingSession : treeMap.get(timeN)){
//                System.out.println(trainingSession);
//            }
//        }





    }
}