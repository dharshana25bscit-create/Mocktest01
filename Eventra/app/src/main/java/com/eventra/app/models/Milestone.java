package com.eventra.app.models;

/**
 * Represents a planning milestone for an Event.
 */
public class Milestone {
    private String milestoneId;
    private String eventId;
    private String title;
    private String description;
    private String targetDate;
    private int progressPercent;
    private boolean achieved;

    public Milestone() {
    }

    public Milestone(String milestoneId, String eventId, String title, String description,
                     String targetDate, int progressPercent, boolean achieved) {
        this.milestoneId = milestoneId;
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.targetDate = targetDate;
        this.progressPercent = progressPercent;
        this.achieved = achieved;
    }

    public String getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(String targetDate) {
        this.targetDate = targetDate;
    }

    public int getProgressPercent() {
        return progressPercent;
    }

    public void setProgressPercent(int progressPercent) {
        this.progressPercent = progressPercent;
    }

    public boolean isAchieved() {
        return achieved;
    }

    public void setAchieved(boolean achieved) {
        this.achieved = achieved;
    }
}
