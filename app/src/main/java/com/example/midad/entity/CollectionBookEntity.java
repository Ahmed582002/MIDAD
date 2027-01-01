package com.example.midad.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import com.example.midad.models.Book;

@Entity(
        tableName = "collection_books",
        primaryKeys = {"collectionId", "workId"},
        foreignKeys = @ForeignKey(
                entity = CollectionEntity.class,
                parentColumns = "id",
                childColumns = "collectionId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {
                @Index("collectionId"),
                @Index("workId")
        }
)
public class CollectionBookEntity {
    @NonNull
    private String collectionId;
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

    public CollectionBookEntity(@NonNull String collectionId, @NonNull String workId,
                                String title, String authorId, String authorName,
                                int coverId, double rating, int pages,
                                int firstYear, long addedAt) {
        this.collectionId = collectionId;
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
    public static CollectionBookEntity fromBook(@NonNull String collectionId, Book book) {
        return new CollectionBookEntity(
                collectionId,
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

    @NonNull public String getCollectionId() { return collectionId; }
    public void setCollectionId(@NonNull String collectionId) { this.collectionId = collectionId; }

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