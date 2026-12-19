package com.example.deadliner.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

@Dao
public abstract class IdeaDao {
    @Query("SELECT * FROM cached_ideas ORDER BY id")
    public abstract Flow<List<CachedIdea>> observe();

    @Query("DELETE FROM cached_ideas")
    protected abstract void clear();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    protected abstract void insert(List<CachedIdea> ideas);

    @Transaction
    public void replaceAll(List<CachedIdea> ideas) {
        clear();
        insert(ideas);
    }
}
