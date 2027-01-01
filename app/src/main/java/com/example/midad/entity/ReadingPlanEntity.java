package com.example.midad.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import com.example.midad.models.PlanStatus;

@Entity(tableName = "reading_plans")
public class ReadingPlanEntity {
    @PrimaryKey
    @NonNull
    private String id;
    @NonNull
    private String workId;
    private String bookTitle;
    private String authorName;
    private int coverId;
    private long startDate;
    private long endDate;
    private int totalPages;
    private int pagesRead;
    private PlanStatus status;
    private String goalNote;
    private String reminderSchedule;
    private long updatedAt;

    public ReadingPlanEntity(@NonNull String id, @NonNull String workId, String bookTitle,
                             String authorName, int coverId, long startDate, long endDate,
                             int totalPages, int pagesRead, PlanStatus status,
                             String goalNote, String reminderSchedule, long updatedAt) {
        this.id = id;
        this.workId = workId;
        this.bookTitle = bookTitle;
        this.authorName = authorName;
        this.coverId = coverId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPages = Math.max(0, totalPages);
        this.pagesRead = Math.max(0, pagesRead);
        this.status = status != null ? status : resolveStatus(this.pagesRead, this.totalPages);
        this.goalNote = goalNote;
        this.reminderSchedule = reminderSchedule;
        this.updatedAt = updatedAt;
    }

    @Ignore
    public int getProgressPercent() {
        if (totalPages <= 0) return 0;
        return Math.min(100, (int) Math.round((pagesRead * 100.0) / totalPages));
    }

    @Ignore
    public void updateProgress(int newPagesRead) {
        this.pagesRead = totalPages > 0
                ? Math.max(0, Math.min(newPagesRead, totalPages))
                : Math.max(0, newPagesRead);
        this.status = resolveStatus(this.pagesRead, this.totalPages);
        this.updatedAt = System.currentTimeMillis();
    }

    public static PlanStatus resolveStatus(int pagesRead, int totalPages) {
        if (pagesRead <= 0) return PlanStatus.WILL_READ;
        if (totalPages > 0 && pagesRead >= totalPages) return PlanStatus.COMPLETED;
        return PlanStatus.READING;
    }

    @NonNull public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    @NonNull public String getWorkId() { return workId; }
    public void setWorkId(@NonNull String workId) { this.workId = workId; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public int getCoverId() { return coverId; }
    public void setCoverId(int coverId) { this.coverId = coverId; }

    public long getStartDate() { return startDate; }
    public void setStartDate(long startDate) { this.startDate = startDate; }

    public long getEndDate() { return endDate; }
    public void setEndDate(long endDate) { this.endDate = endDate; }

    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = Math.max(0, totalPages); }

    public int getPagesRead() { return pagesRead; }
    public void setPagesRead(int pagesRead) { this.pagesRead = Math.max(0, pagesRead); }

    public PlanStatus getStatus() { return status; }
    public void setStatus(PlanStatus status) { this.status = status; }

    public String getGoalNote() { return goalNote; }
    public void setGoalNote(String goalNote) { this.goalNote = goalNote; }

    public String getReminderSchedule() { return reminderSchedule; }
    public void setReminderSchedule(String reminderSchedule) { this.reminderSchedule = reminderSchedule; }

    public long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(long updatedAt) { this.updatedAt = updatedAt; }
}