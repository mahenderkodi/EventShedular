package com.scheduler.service;

import com.scheduler.model.Event;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class EventManager {

    private List<Event> events = new ArrayList<>();

    // Add Event
    public void addEvent(String title, String description,
                         int year, int month, int day,
                         int hour, int minute) {

        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day, hour, minute);

        Date eventDate = calendar.getTime();
        events.add(new Event(title, description, eventDate));
    }

    // View All Events
    public void viewAllEvents() {
        if (events.isEmpty()) {
            System.out.println("No events scheduled.");
            return;
        }

        for (Event event : events) {
            System.out.println(event);
        }
    }

    // View Upcoming Events
    public void viewUpcomingEvents() {
        Date now = new Date();
        boolean found = false;

        for (Event event : events) {
            if (event.getEventDate().after(now)) {
                System.out.println(event);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No upcoming events.");
        }
    }

    // View Overdue Events
    public void viewOverdueEvents() {
        Date now = new Date();
        boolean found = false;

        for (Event event : events) {
            if (event.getEventDate().before(now)) {
                System.out.println(event);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No overdue events.");
        }
    }
}
