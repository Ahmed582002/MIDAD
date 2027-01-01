package com.example.midad.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "collections")
public class CollectionEntity {
    @PrimaryKey
    @NonNull
    private String id;
    @NonNull
    private String title;
    private String description;
    private String cover;
    private long createdAt;
    private long updatedAt;

    public CollectionEntity(@NonNull String id, @NonNull String title, String description,
                            String cover, long createdAt, long updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.cover = cover;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @NonNull public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    @NonNull public String getTitle() { return title; }
    public void setTitle(@NonNull String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCover() { return cover; }
    public void setCover(String cover) { this.cover = cover; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    public long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(long updatedAt) { this.updatedAt = updatedAt; }
}
