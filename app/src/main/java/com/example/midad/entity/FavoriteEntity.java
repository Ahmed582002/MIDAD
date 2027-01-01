package com.example.midad.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import com.example.midad.models.Book;

@Entity(tableName = "favorites")
public class FavoriteEntity {
    @PrimaryKey
    @NonNull
    private String workId;
    private String title;
    private String authorId;
    private String authorName;
    private int coverId;
    private double rating;
    private int pages;
    private int firstYear;
    private long addedAt;

    public FavoriteEntity(@NonNull String workId, String title, String authorId,
                          String authorName, int coverId, double rating,
                          int pages, int firstYear, long addedAt) {
        this.workId = workId;
        this.title = title;
        this.authorId = authorId;
        this.authorName = authorName;
        this.coverId = coverId;
        this.rating = rating;
        this.pages = pages;
        this.firstYear = firstYear;
        this.addedAt = addedAt;
    }

    @Ignore
    public static FavoriteEntity fromBook(Book book) {
        return new FavoriteEntity(
                book.getWorkId(),
                book.getTitle(),
                book.getAuthorId(),
                book.getAuthorName(),
                book.getCoverId(),
                book.getRating(),
                book.getPages(),
                book.getFirstYear(),
                System.currentTimeMillis()
        );
    }

    public Book toBook() {
        return new Book(workId, title, authorId, authorName, coverId, rating, pages, firstYear);
    }

    @NonNull public String getWorkId() { return workId; }
    public void setWorkId(@NonNull String workId) { this.workId = workId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthorId() { return authorId; }
    public void setAuthorId(String authorId) { this.authorId = authorId; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public int getCoverId() { return coverId; }
    public void setCoverId(int coverId) { this.coverId = coverId; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }

    public int getFirstYear() { return firstYear; }
    public void setFirstYear(int firstYear) { this.firstYear = firstYear; }

    public long getAddedAt() { return addedAt; }
    public void setAddedAt(long addedAt) { this.addedAt = addedAt; }
}