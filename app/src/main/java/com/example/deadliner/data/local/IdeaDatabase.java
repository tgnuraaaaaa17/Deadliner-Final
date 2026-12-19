package com.example.deadliner.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {CachedIdea.class}, version = 1, exportSchema = false)
public abstract class IdeaDatabase extends RoomDatabase {
    public abstract IdeaDao ideas();
}
