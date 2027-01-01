package com.example.midad.DAO;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.midad.entity.CollectionBookEntity;
import com.example.midad.entity.CollectionEntity;
import com.example.midad.entity.CollectionWithCount;
import java.util.List;

@Dao
public interface CollectionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertCollection(CollectionEntity collection);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertCollections(List<CollectionEntity> collections);

    @Update
    void updateCollection(CollectionEntity collection);

    @Delete
    void deleteCollection(CollectionEntity collection);

    @Query("DELETE FROM collections WHERE id = :collectionId")
    void deleteCollectionById(String collectionId);

    @Query("SELECT c.*, COUNT(cb.workId) AS bookCount " +
            "FROM collections c " +
            "LEFT JOIN collection_books cb ON c.id = cb.collectionId " +
            "GROUP BY c.id " +
            "ORDER BY c.updatedAt DESC")
    LiveData<List<CollectionWithCount>> getCollectionsWithCount();

    @Query("SELECT * FROM collections ORDER BY updatedAt DESC")
    List<CollectionEntity> getAllCollectionsSync();

    @Query("SELECT * FROM collections WHERE id = :collectionId LIMIT 1")
    LiveData<CollectionEntity> getCollectionById(String collectionId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void addBookToCollection(CollectionBookEntity collectionBook);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void addBooksToCollection(List<CollectionBookEntity> collectionBooks);

    @Query("DELETE FROM collection_books WHERE collectionId = :collectionId AND workId = :workId")
    void removeBookFromCollection(String collectionId, String workId);

    @Query("SELECT * FROM collection_books WHERE collectionId = :collectionId ORDER BY addedAt DESC")
    LiveData<List<CollectionBookEntity>> getBooksInCollection(String collectionId);

    @Query("SELECT * FROM collection_books")
    List<CollectionBookEntity> getAllCollectionBooksSync();

    @Query("SELECT collectionId FROM collection_books WHERE workId = :workId")
    LiveData<List<String>> getCollectionIdsForBook(String workId);

    @Query("DELETE FROM collections")
    void clearAllCollections();
}