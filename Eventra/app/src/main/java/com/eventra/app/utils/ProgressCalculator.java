package com.eventra.app.utils;

import com.eventra.app.models.EventTask;
import com.eventra.app.models.Milestone;

import java.util.List;

/**
 * Calculates task, milestone, and overall progress percentages for an Event.
 */
public final class ProgressCalculator {

    private ProgressCalculator() {
    }

    public static int calculateTaskProgress(List<EventTask> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return 0;
        }
        int completedCount = 0;
        for (EventTask task : tasks) {
            if (task != null && task.isCompleted()) {
                completedCount++;
            }
        }
        return Math.round((completedCount * 100f) / tasks.size());
    }

    public static int calculateMilestoneProgress(List<Milestone> milestones) {
        if (milestones == null || milestones.isEmpty()) {
            return 0;
        }
        int totalPercent = 0;
        for (Milestone milestone : milestones) {
            if (milestone != null) {
                totalPercent += milestone.isAchieved() ? 100 : Math.max(0, Math.min(100, milestone.getProgressPercent()));
            }
        }
        return Math.round(totalPercent / (float) milestones.size());
    }

    public static int calculateOverallProgress(List<EventTask> tasks, List<Milestone> milestones) {
        boolean hasTasks = tasks != null && !tasks.isEmpty();
        boolean hasMilestones = milestones != null && !milestones.isEmpty();

        if (!hasTasks && !hasMilestones) {
            return 0;
        } else if (hasTasks && !hasMilestones) {
            return calculateTaskProgress(tasks);
        } else if (!hasTasks) {
            return calculateMilestoneProgress(milestones);
        }
        return Math.round((calculateTaskProgress(tasks) + calculateMilestoneProgress(milestones)) / 2f);
    }
}
