package com.example.midad.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "search_history",
        indices = {@Index(value = "query", unique = true)}
)
public class SearchHistoryEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    @NonNull
    private String query;
    private long searchedAt;

    public SearchHistoryEntity(int id, @NonNull String query, long searchedAt) {
        this.id = id;
        this.query = query;
        this.searchedAt = searchedAt;
    }

    @Ignore
    public SearchHistoryEntity(@NonNull String query, long searchedAt) {
        this(0, query, searchedAt);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @NonNull public String getQuery() { return query; }
    public void setQuery(@NonNull String query) { this.query = query; }

    public long getSearchedAt() { return searchedAt; }
    public void setSearchedAt(long searchedAt) { this.searchedAt = searchedAt; }
}