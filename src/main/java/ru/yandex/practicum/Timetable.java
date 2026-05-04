package ru.yandex.practicum;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {

        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

         if (!timetable.containsKey(dayOfWeek)){
             timetable.put(dayOfWeek, new TreeMap<>());
         }

         if (!timetable.get(dayOfWeek).containsKey(timeOfDay)){
             timetable.get(dayOfWeek).put(timeOfDay, new ArrayList<>());
         }

         timetable.get(dayOfWeek).get(timeOfDay).add(trainingSession);

    }

    public Map<TimeOfDay, ArrayList<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        if (timetable.containsKey(dayOfWeek)) {
            return timetable.get(dayOfWeek);
        }
            return Map.of();
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {

        if (timetable.containsKey(dayOfWeek) && timetable.get(dayOfWeek).containsKey(timeOfDay)){
                return timetable.get(dayOfWeek).get(timeOfDay);
        }
        return List.of();
    }

}