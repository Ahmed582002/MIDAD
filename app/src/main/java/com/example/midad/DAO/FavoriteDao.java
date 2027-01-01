package com.example.midad.DAO;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.midad.entity.FavoriteEntity;
import java.util.List;

@Dao
public interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FavoriteEntity favorite);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<FavoriteEntity> favorites);

    @Query("DELETE FROM favorites WHERE workId = :workId")
    void deleteByWorkId(String workId);

    @Query("SELECT * FROM favorites ORDER BY addedAt DESC")
    LiveData<List<FavoriteEntity>> getAllFavorites();

    @Query("SELECT * FROM favorites ORDER BY addedAt DESC")
    List<FavoriteEntity> getAllFavoritesSync();

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE workId = :workId)")
    LiveData<Boolean> isFavorite(String workId);

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE workId = :workId)")
    boolean isFavoriteSync(String workId);

    @Query("DELETE FROM favorites")
    void clearAll();
}