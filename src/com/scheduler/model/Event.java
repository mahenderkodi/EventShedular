package com.scheduler.model;

import java.util.Date;
	
public class Event {

    private String title;
    private String description;
    private Date eventDate;

    public Event(String title, String description, Date eventDate) {
        this.title = title;
        this.description = description;
        this.eventDate = eventDate;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Date getEventDate() {
        return eventDate;
    }

    @Override
    public String toString() {
        return "Event{" +
                "Title='" + title + '\'' +
                ", Description='" + description + '\'' +
                ", Date=" + eventDate +
                '}';
    }
}
