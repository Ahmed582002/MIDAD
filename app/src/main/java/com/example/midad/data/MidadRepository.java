package com.example.midad.data;

import android.content.Context;
import androidx.lifecycle.LiveData;

import com.example.midad.DAO.CollectionDao;
import com.example.midad.DAO.FavoriteDao;
import com.example.midad.DAO.MidadDatabase;
import com.example.midad.DAO.ReadingPlanDao;
import com.example.midad.DAO.SearchHistoryDao;
import com.example.midad.entity.CollectionBookEntity;
import com.example.midad.entity.CollectionEntity;
import com.example.midad.entity.CollectionWithCount;
import com.example.midad.entity.FavoriteEntity;
import com.example.midad.entity.ReadingPlanEntity;
import com.example.midad.entity.SearchHistoryEntity;
import com.example.midad.models.Book;
import com.example.midad.models.PlanStatus;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class MidadRepository {
    private final FavoriteDao favoriteDao;
    private final ReadingPlanDao readingPlanDao;
    private final CollectionDao collectionDao;
    private final SearchHistoryDao searchHistoryDao;
    private final ExecutorService executor;

    public MidadRepository(Context context) {
        MidadDatabase db = MidadDatabase.getInstance(context);
        this.favoriteDao = db.favoriteDao();
        this.readingPlanDao = db.readingPlanDao();
        this.collectionDao = db.collectionDao();
        this.searchHistoryDao = db.searchHistoryDao();
        this.executor = MidadDatabase.databaseWriteExecutor;
    }

    // ==================== FAVORITES ====================

    public LiveData<List<FavoriteEntity>> getAllFavorites() {
        return favoriteDao.getAllFavorites();
    }

    public LiveData<Boolean> isFavorite(String workId) {
        return favoriteDao.isFavorite(workId);
    }

    public void addFavorite(Book book) {
        executor.execute(() -> favoriteDao.insert(FavoriteEntity.fromBook(book)));
    }

    public void removeFavorite(String workId) {
        executor.execute(() -> favoriteDao.deleteByWorkId(workId));
    }

    public void toggleFavorite(Book book) {
        executor.execute(() -> {
            if (favoriteDao.isFavoriteSync(book.getWorkId())) {
                favoriteDao.deleteByWorkId(book.getWorkId());
            } else {
                favoriteDao.insert(FavoriteEntity.fromBook(book));
            }
        });
    }

    // ==================== READING PLANS ====================

    public LiveData<List<ReadingPlanEntity>> getAllPlans() {
        return readingPlanDao.getAllPlans();
    }

    public LiveData<List<ReadingPlanEntity>> getPlansByStatus(PlanStatus status) {
        return readingPlanDao.getPlansByStatus(status);
    }

    public LiveData<ReadingPlanEntity> getPlanById(String planId) {
        return readingPlanDao.getPlanById(planId);
    }

    public LiveData<ReadingPlanEntity> getPlanByWorkId(String workId) {
        return readingPlanDao.getPlanByWorkId(workId);
    }

    public LiveData<ReadingPlanEntity> getNextActivePlan() {
        return readingPlanDao.getNextActivePlan();
    }

    public void savePlan(ReadingPlanEntity plan) {
        plan.setStatus(ReadingPlanEntity.resolveStatus(plan.getPagesRead(), plan.getTotalPages()));
        plan.setUpdatedAt(System.currentTimeMillis());
        executor.execute(() -> readingPlanDao.insert(plan));
    }

    public void updatePlanProgress(ReadingPlanEntity plan, int newPagesRead) {
        plan.updateProgress(newPagesRead);
        executor.execute(() -> readingPlanDao.update(plan));
    }

    public void reschedulePlan(ReadingPlanEntity plan, long newStartDate, long newEndDate) {
        plan.setStartDate(newStartDate);
        plan.setEndDate(newEndDate);
        plan.setUpdatedAt(System.currentTimeMillis());
        executor.execute(() -> readingPlanDao.update(plan));
    }

    public void deletePlan(String planId) {
        executor.execute(() -> readingPlanDao.deleteById(planId));
    }

    // ==================== COLLECTIONS ====================

    public LiveData<List<CollectionWithCount>> getCollectionsWithCount() {
        return collectionDao.getCollectionsWithCount();
    }

    public LiveData<CollectionEntity> getCollectionById(String collectionId) {
        return collectionDao.getCollectionById(collectionId);
    }

    public LiveData<List<CollectionBookEntity>> getBooksInCollection(String collectionId) {
        return collectionDao.getBooksInCollection(collectionId);
    }

    public LiveData<List<String>> getCollectionIdsForBook(String workId) {
        return collectionDao.getCollectionIdsForBook(workId);
    }

    public void saveCollection(CollectionEntity collection) {
        collection.setUpdatedAt(System.currentTimeMillis());
        executor.execute(() -> collectionDao.insertCollection(collection));
    }

    public void updateCollection(CollectionEntity collection) {
        collection.setUpdatedAt(System.currentTimeMillis());
        executor.execute(() -> collectionDao.updateCollection(collection));
    }

    public void deleteCollection(String collectionId) {
        executor.execute(() -> collectionDao.deleteCollectionById(collectionId));
    }

    public void addBookToCollection(String collectionId, Book book) {
        executor.execute(() ->
                collectionDao.addBookToCollection(CollectionBookEntity.fromBook(collectionId, book)));
    }

    public void removeBookFromCollection(String collectionId, String workId) {
        executor.execute(() ->
                collectionDao.removeBookFromCollection(collectionId, workId));
    }

    // ==================== SEARCH HISTORY ====================

    public LiveData<List<SearchHistoryEntity>> getRecentSearches(int limit) {
        return searchHistoryDao.getRecentSearches(limit);
    }

    public void saveSearchQuery(String query) {
        String trimmed = query == null ? "" : query.trim();
        if (trimmed.isEmpty()) return;
        executor.execute(() ->
                searchHistoryDao.insert(new SearchHistoryEntity(trimmed, System.currentTimeMillis())));
    }

    public void deleteSearchItem(int id) {
        executor.execute(() -> searchHistoryDao.deleteById(id));
    }

    public void clearSearchHistory() {
        executor.execute(searchHistoryDao::clearAll);
    }

    // ==================== SYNC / LOGOUT HELPERS ====================

    public List<FavoriteEntity> getFavoritesSnapshotSync() {
        return favoriteDao.getAllFavoritesSync();
    }

    public List<ReadingPlanEntity> getPlansSnapshotSync() {
        return readingPlanDao.getAllPlansSync();
    }

    public List<CollectionEntity> getCollectionsSnapshotSync() {
        return collectionDao.getAllCollectionsSync();
    }

    public List<CollectionBookEntity> getCollectionBooksSnapshotSync() {
        return collectionDao.getAllCollectionBooksSync();
    }

    public void restoreFromCloud(List<FavoriteEntity> favorites,
                                 List<ReadingPlanEntity> plans,
                                 List<CollectionEntity> collections,
                                 List<CollectionBookEntity> collectionBooks) {
        executor.execute(() -> {
            if (favorites != null) favoriteDao.insertAll(favorites);
            if (plans != null) readingPlanDao.insertAll(plans);
            if (collections != null) collectionDao.insertCollections(collections);
            if (collectionBooks != null) collectionDao.addBooksToCollection(collectionBooks);
        });
    }

    public void clearAllUserData() {
        executor.execute(() -> {
            favoriteDao.clearAll();
            readingPlanDao.clearAll();
            collectionDao.clearAllCollections(); // cascades to collection_books
        });
    }
}