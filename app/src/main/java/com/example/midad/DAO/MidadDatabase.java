package com.example.midad.DAO;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.example.midad.data.Converters;
import com.example.midad.entity.CollectionBookEntity;
import com.example.midad.entity.CollectionEntity;
import com.example.midad.entity.FavoriteEntity;
import com.example.midad.entity.ReadingPlanEntity;
import com.example.midad.entity.SearchHistoryEntity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(
        entities = {
                FavoriteEntity.class,
                ReadingPlanEntity.class,
                CollectionEntity.class,
                CollectionBookEntity.class,
                SearchHistoryEntity.class
        },
        version = 1,
        exportSchema = false
)
@TypeConverters({Converters.class})
public abstract class MidadDatabase extends RoomDatabase {

    private static final String DB_NAME = "midad_database";
    private static volatile MidadDatabase INSTANCE;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);
    public abstract FavoriteDao favoriteDao();
    public abstract ReadingPlanDao readingPlanDao();
    public abstract CollectionDao collectionDao();
    public abstract SearchHistoryDao searchHistoryDao();

    public static MidadDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (MidadDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    MidadDatabase.class,
                                    DB_NAME
                            )
                            .fallbackToDestructiveMigration(true)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}