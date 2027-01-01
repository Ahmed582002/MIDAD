package com.example.midad.DAO;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.midad.entity.ReadingPlanEntity;
import com.example.midad.models.PlanStatus;
import java.util.List;

@Dao
public interface ReadingPlanDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ReadingPlanEntity plan);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ReadingPlanEntity> plans);

    @Update
    void update(ReadingPlanEntity plan);

    @Delete
    void delete(ReadingPlanEntity plan);

    @Query("DELETE FROM reading_plans WHERE id = :planId")
    void deleteById(String planId);

    @Query("SELECT * FROM reading_plans ORDER BY endDate ASC")
    LiveData<List<ReadingPlanEntity>> getAllPlans();

    @Query("SELECT * FROM reading_plans ORDER BY endDate ASC")
    List<ReadingPlanEntity> getAllPlansSync();

    @Query("SELECT * FROM reading_plans WHERE status = :status ORDER BY endDate ASC")
    LiveData<List<ReadingPlanEntity>> getPlansByStatus(PlanStatus status);

    @Query("SELECT * FROM reading_plans WHERE id = :planId LIMIT 1")
    LiveData<ReadingPlanEntity> getPlanById(String planId);

    @Query("SELECT * FROM reading_plans WHERE workId = :workId LIMIT 1")
    LiveData<ReadingPlanEntity> getPlanByWorkId(String workId);

    @Query("SELECT * FROM reading_plans WHERE status != 'COMPLETED' ORDER BY endDate ASC LIMIT 1")
    LiveData<ReadingPlanEntity> getNextActivePlan();

    @Query("DELETE FROM reading_plans")
    void clearAll();
}