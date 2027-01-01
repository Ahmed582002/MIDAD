package com.example.midad.DAO;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.midad.entity.SearchHistoryEntity;
import java.util.List;

@Dao
public interface SearchHistoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(SearchHistoryEntity item);

    @Query("SELECT * FROM search_history ORDER BY searchedAt DESC LIMIT :limit")
    LiveData<List<SearchHistoryEntity>> getRecentSearches(int limit);

    @Query("DELETE FROM search_history WHERE id = :id")
    void deleteById(int id);

    @Query("DELETE FROM search_history")
    void clearAll();
}